package com.urway.careership_android.LiveFeeds;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.WebServices.User_WebHit_GET_getUserDetails;
import com.urway.careership_android.HomeAuxiliries.InterestTagsAdapter;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blog_WebHit_Post_registerReportOnUser;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.LiveFeeds.WebServices.Connections_WebHit_GET_getInterestedUserProfile;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Setting_WebHit_Post_updateProfile;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserProfileFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;
    EditText edtSearch;
    TextView txvNoData;
    TextView txvHeader;
    ImageView imvFilter, imvCapture;
    CircleImageView imvUser;
    RelativeLayout rlRightButton, rlBack, rlCapture, rlMenu;
    RelativeLayout rlConnectContainer;
    TextView txvName, txvAbout, txvCurrentlyDo, txvCurrentlyLive, txvInsta, txvTwitter,
            txvLinkedIn, txvTiktok, txvMentorLable;
    RecyclerView rcvInterestTags;
    RecyclerView rcvQuestions;

    Button btnPanelCancel, btnPanelSave, btnQuestionsCancel;
    EditText edtPanelMessage;

    InterestTagsAdapter adapter;
    ProfileQuestionsAdapter profileQuestionsAdapter;
    ArrayList<DModel_InterestTags> listData;
    ArrayList<DModel_QuestionAnswers> listQuestions;

    File file;

    String userId = "";
    boolean isConnect = true;

    boolean isCardsEnded = false;
    boolean isApiCalling = false;
    private boolean isSwipeInProgress = false;
    private boolean isMyProfile = false;
    private boolean isComingFromMentor = false;

    String strUserId = "";
    IBadgeUpdateListener iBadgeUpdateListener;

    SlidingUpPanelLayout slidingUpPanelLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_user_profile, container, false);
        init();
        bindHeader(frg);
        bindViews(frg);

        if (isComingFromMentor) {
            requestUserProfile(strUserId);
        } else {
            requestGetUser(strUserId);
        }


        return frg;
    }

    void init() {
//        iBadgeUpdateListener =(IBadgeUpdateListener)getActivity();
//
//        iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);
        listData = new ArrayList<>();
        listQuestions = new ArrayList<>();
        Bundle bundle = this.getArguments();
        if (bundle != null) {
            strUserId = bundle.getString("key_user_id", "");
            isMyProfile = bundle.getBoolean("key_is_my_profile", false);
            isComingFromMentor = bundle.getBoolean("key_is_mentor", false);
            Log.d("LOG_", "is mentore: " + isComingFromMentor);
//            strUserId = "146";
        }
    }

    void bindHeader(View frg) {
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
//        imvUser = frg.findViewById(R.id.header_imv_user);
        rlRightButton = frg.findViewById(R.id.header_rl_right_button);
        rlBack = frg.findViewById(R.id.header_rl_back);
        imvFilter = frg.findViewById(R.id.frg_connect_imv_switch);
        rlMenu = frg.findViewById(R.id.header_rl_right_menu);

        rlRightButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navToEditProfileFragment();

            }
        });

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            }
        });

        rlMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
            }
        });

        if (isMyProfile) {
            rlRightButton.setVisibility(View.VISIBLE);
            rlMenu.setVisibility(View.GONE);
        } else {
            rlRightButton.setVisibility(View.GONE);
            rlMenu.setVisibility(View.VISIBLE);
        }
    }

    private void navToEditProfileFragment() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new EditProfileFragment();
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_EditProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_EditProfileFragment);
        ft.hide(this);
        ft.commit();
    }


    void bindViews(View frg) {

        txvName = frg.findViewById(R.id.frg_user_profile_txv_name);
        txvAbout = frg.findViewById(R.id.frg_user_profile_txv_about);
        txvCurrentlyDo = frg.findViewById(R.id.frg_user_profile_txv_currently_do);
        txvCurrentlyLive = frg.findViewById(R.id.frg_user_profile_txv_currently_live);
        txvInsta = frg.findViewById(R.id.frg_user_profile_txv_insta);
        txvLinkedIn = frg.findViewById(R.id.frg_user_profile_txv_linkedin);
        txvTwitter = frg.findViewById(R.id.frg_user_profile_txv_twitter);
        txvTiktok = frg.findViewById(R.id.frg_user_profile_txv_tiktok);
        txvMentorLable = frg.findViewById(R.id.frg_user_profile_txv_mentor);

        imvUser = frg.findViewById(R.id.frg_user_profile_imv_user);

        imvCapture = frg.findViewById(R.id.frg_user_profile_imv_capture);
        rlCapture = frg.findViewById(R.id.frg_user_profile_rl_capture);

        rcvInterestTags = frg.findViewById(R.id.frg_user_profile_rcv_tags);
        rcvQuestions = frg.findViewById(R.id.frg_user_profile_rcv_questions);

        slidingUpPanelLayout = frg.findViewById(R.id.sliding_layout);
        btnPanelSave = frg.findViewById(R.id.lay_panel_dynamic_questions_btn_report);
        btnPanelCancel = frg.findViewById(R.id.lay_panel_dynamic_questions_btn_cancel);
        edtPanelMessage = frg.findViewById(R.id.frg_signin_edt_message);

        slidingUpPanelLayout.addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() {
            @Override
            public void onPanelSlide(View panel, float slideOffset) {

            }

            @Override
            public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
                if (newState.toString().equals("EXPANDED")) {
                } else {

                }
            }
        });

        btnPanelCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            }
        });
        btnPanelSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtPanelMessage.getText().toString().length() > 0) {
                    slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
                    requestReportUser(strUserId, edtPanelMessage.getText().toString());
                }
            }
        });

        if (isMyProfile) {
            imvCapture.setVisibility(View.VISIBLE);
            imvCapture.setEnabled(true);
        } else {
            imvCapture.setVisibility(View.GONE);
            imvCapture.setEnabled(false);
        }

        rlCapture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callImagePicker();

            }
        });

        txvTwitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(txvTwitter.getText().toString().length()>0 && !txvTwitter.getText().toString().equalsIgnoreCase("Not available")){
                    navigateToTwitter(txvTwitter.getText().toString());
                }
            }
        });

        txvTiktok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(txvTiktok.getText().toString().length()>0&& !txvTiktok.getText().toString().equalsIgnoreCase("Not available")){
                    navigateToTiktok(txvTiktok.getText().toString());
                }
            }
        });

        txvLinkedIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(txvLinkedIn.getText().toString().length()>0&& !txvLinkedIn.getText().toString().equalsIgnoreCase("Not available")){
                    navigateToLinkedIn(txvLinkedIn.getText().toString());
                }
            }
        });

        txvInsta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(txvInsta.getText().toString().length()>0 && !txvInsta.getText().toString().equalsIgnoreCase("Not available")){
                    navigateToInsta(txvInsta.getText().toString());
                }
            }
        });

    }

    void callImagePicker() {
        showProgDialog();
        ImagePicker.with(getActivity())
                .compress(1024)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(1080, 1080)    //Final image resolution will be less than 1080 x 1080(Optional)
                .start();

    }

    public void updateImage(Uri uri, File _file) {


        file = _file;

        requestUpdateProfile(uri);
    }

    public Dialog progressDialog;

    private void showProgDialog() {
        progressDialog = new Dialog(getActivity(), R.style.AppTheme);
        progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        progressDialog.setContentView(R.layout.dialog_progress);
        progressDialog.setCancelable(false);
        progressDialog.show();
    }

    public void dismissProgDialog() {
        if (progressDialog != null)
            progressDialog.dismiss();
    }

    public void requestReportUser(String id, String comment) {
        showProgDialog();
        Blog_WebHit_Post_registerReportOnUser blogWebHitPostRegisterReportOnUser = new Blog_WebHit_Post_registerReportOnUser();
        blogWebHitPostRegisterReportOnUser.reportUser(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showReportUserResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showReportUserResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, id, comment);
    }

    void showReportUserResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Blog_WebHit_Post_registerReportOnUser.responseObject != null) {

                CustomToast.showToastMessage(getActivity(), "Your report for this user is submitted", Toast.LENGTH_LONG);


            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestUpdateProfile(Uri uri) {
        if (file != null) {
            Setting_WebHit_Post_updateProfile setting_webHit_post_updateProfile = new Setting_WebHit_Post_updateProfile();
            setting_webHit_post_updateProfile.updateProfile(new IWebCallback() {
                                                                @Override
                                                                public void onWebResult(boolean isSuccess, String strMsg) {
                                                                    showUpdateProfileResults(isSuccess, strMsg,uri);
                                                                }

                                                                @Override
                                                                public void onWebException(Exception ex) {
                                                                    showUpdateProfileResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()), uri);
                                                                }
                                                            }, "", "", null, null,
                    "", "", "", "", "", "", "", file);
        }
    }

    void showUpdateProfileResults(boolean isSuccess, String strMsg, Uri uri) {
        dismissProgDialog();
        if (isSuccess) {
            CustomToast.showToastMessage(getActivity(), "Profile image updated successfully", Toast.LENGTH_SHORT);
            imvUser.setImageURI(uri);

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestGetUser(String _userId) {
        showProgDialog();
        Connections_WebHit_GET_getInterestedUserProfile homeWebHitGetGetInterestBaseUsers = new Connections_WebHit_GET_getInterestedUserProfile();
        homeWebHitGetGetInterestBaseUsers.getAllConnectedUsers(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showGetUsersResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showGetUsersResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, _userId);
    }

    void showGetUsersResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Connections_WebHit_GET_getInterestedUserProfile.responseObject != null &&
                    Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData() != null) {


                if (Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getFull_name() != null) {
                    txvName.setText(Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getFull_name());
                } else {
                    txvName.setText("--");
                }

                if (Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getAbout() != null) {
                    txvAbout.setText(Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getAbout());
                } else {
                    txvAbout.setText("--");
                }

                if (Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getCurrently_do() != null) {
                    txvCurrentlyDo.setText(Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getCurrently_do());
                } else {
                    txvCurrentlyDo.setText("--");
                }

                if (Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getNationality() != null) {
                    txvCurrentlyLive.setText(Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getNationality());
                } else {
                    txvCurrentlyLive.setText("--");
                }

                if (Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getRole() != null) {
                    if (Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getRole().equalsIgnoreCase("mentor")){
                        txvMentorLable.setVisibility(View.VISIBLE);
                    }else {
                        txvMentorLable.setVisibility(View.GONE);
                    }
                } else {
                    txvMentorLable.setVisibility(View.GONE);
                }

                String image = Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getImage();

                if (image != null && image.length() > 0) {
                  /*  Picasso.get()
                            .load((getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + image)))
                            .rotate((FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + image)))
                            .placeholder(R.drawable.shp_circle_gray_gradient)
                            .into(imvUser);*/

                    Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + image))
                            .placeholder(R.drawable.shp_circle_gray_gradient).into(imvUser);
                }

                String response = Connections_WebHit_GET_getInterestedUserProfile.strResponseFinal;

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject jsonObject1 = jsonObject.getJSONObject("data");
                    JSONObject socialLinks = null;

                    if (jsonObject1.has("social_links") && !jsonObject1.isNull("social_links")) {
                        socialLinks = jsonObject1.getJSONObject("social_links");
                    }

                    if (socialLinks != null) {
                        String strInsta = "Not available";
                        String strLinkedIn = "Not available";
                        String strTwitter = "Not available";
                        String strTiktok = "Not available";

                        if (socialLinks.has("instagram")) {
                            strInsta = socialLinks.getString("instagram");
                        }
                        if (socialLinks.has("twitter")) {
                            strTwitter = socialLinks.getString("twitter");
                        }
                        if (socialLinks.has("tiktok")) {
                            strTiktok = socialLinks.getString("tiktok");
                        }
                        if (socialLinks.has("linkedin")) {
                            strLinkedIn = socialLinks.getString("linkedin");
                        }

                        txvInsta.setText(strInsta);
                        txvLinkedIn.setText(strTwitter);
                        txvTwitter.setText(strTiktok);
                        txvTiktok.setText(strLinkedIn);
                    } else {
                        txvInsta.setText("Not available");
                        txvLinkedIn.setText("Not available");
                        txvTwitter.setText("Not available");
                        txvTiktok.setText("Not available");
                    }


                    String response1 = Connections_WebHit_GET_getInterestedUserProfile.strResponseFinal;

                    JSONObject jsonObjectOther = new JSONObject(response1);
                    JSONObject data = jsonObjectOther.getJSONObject("data");
                    JSONObject otherQuestions = null;

                    if (jsonObject1.has("other_question_answer") && !jsonObject1.isNull("other_question_answer")) {
                        otherQuestions = data.getJSONObject("other_question_answer");


//                    String otherQuestions = Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getOther_question_answer();

                        if (otherQuestions != null) {


                            // Parse the JSON string into a JsonObject

                            JsonObject newJsonObj = JsonParser.parseString(otherQuestions.toString()).getAsJsonObject();

                            // Convert the JsonObject to a string array
                            String[] stringArray = new String[newJsonObj.size()];
                            int index = 0;

                            for (String key : newJsonObj.keySet()) {
                                String value = newJsonObj.get(key).getAsString();
                                stringArray[index++] = key + ": " + value;
                                DModel_QuestionAnswers dModelQuestionAnswers = new DModel_QuestionAnswers();
                                dModelQuestionAnswers.setQuestion(key);
                                dModelQuestionAnswers.setAnswer(value);
                                listQuestions.add(dModelQuestionAnswers);
                            }

                            if (profileQuestionsAdapter == null) {

                                profileQuestionsAdapter = new ProfileQuestionsAdapter(new IAdapterCallback() {
                                    @Override
                                    public void onAdapterEventFired(int eventId, int position) {
                                        switch (eventId) {

                                        }

                                    }
                                }, getActivity(), listQuestions);

                                LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                                rcvQuestions.setLayoutManager(layoutManager);
                                rcvQuestions.setAdapter(profileQuestionsAdapter);
                            } else
                                adapter.notifyDataSetChanged();

                            Log.d("LOG_C", "other questions answers " + stringArray.length);

                        }
                    }

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

                String interestTags = Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getInterestTags();

                if (interestTags != null && interestTags.length() > 0) {
                    List<String> tags = Arrays.asList(interestTags.split("\\s*,\\s*"));
                    Log.d("LOG_C", "before tags: " + interestTags);
                    Log.d("LOG_C", "after tags: " + tags.size());
                    for (int i = 0; i < tags.size(); i++) {
                        DModel_InterestTags dModel_interestTags = new DModel_InterestTags();
                        dModel_interestTags.setName(tags.get(i));
                        dModel_interestTags.setImage("");
                        dModel_interestTags.setSelected(true);
                        listData.add(dModel_interestTags);
                    }

                    if (adapter == null) {

                        adapter = new InterestTagsAdapter(new IAdapterCallback() {
                            @Override
                            public void onAdapterEventFired(int eventId, int position) {
                                switch (eventId) {

                                }

                            }
                        }, getActivity(), listData);

                        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false);
                        rcvInterestTags.setLayoutManager(layoutManager);
                        rcvInterestTags.setAdapter(adapter);
                    } else
                        adapter.notifyDataSetChanged();

                }


            } else {
                Log.d("LOG_C", "showGetUsersResults: else called");
            }

        } else {
//            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    public void requestUserProfile(String _userId) {
        showProgDialog();
        User_WebHit_GET_getUserDetails homeWebHitGetGetInterestBaseUsers = new User_WebHit_GET_getUserDetails();
        homeWebHitGetGetInterestBaseUsers.getUserDetails(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showUserProfile(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showUserProfile(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, _userId);
    }

    void showUserProfile(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (User_WebHit_GET_getUserDetails.responseObject != null &&
                    User_WebHit_GET_getUserDetails.responseObject.getData() != null) {


                if (User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getFull_name() != null) {
                    txvName.setText(User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getFull_name());
                } else {
                    txvName.setText("--");
                }

                if (User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getAbout() != null) {
                    txvAbout.setText(User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getAbout());
                } else {
                    txvAbout.setText("--");
                }

                if (User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getCurrently_do() != null) {
                    txvCurrentlyDo.setText(User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getCurrently_do());
                } else {
                    txvCurrentlyDo.setText("--");
                }

                if (User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getNationality() != null) {
                    txvCurrentlyLive.setText(User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getNationality());
                } else {
                    txvCurrentlyLive.setText("--");
                }

                if (User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getRole() != null) {
                    if (User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getRole().equalsIgnoreCase("mentor")){
                        txvMentorLable.setVisibility(View.VISIBLE);
                    }else {
                        txvMentorLable.setVisibility(View.GONE);
                    }
                } else {
                    txvMentorLable.setVisibility(View.GONE);
                }

                String image = User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getImage();

                if (image != null && image.length() > 0) {
                  /*  Picasso.get()
                            .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + image))
                            .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + image))
                            .placeholder(R.drawable.shp_circle_gray_gradient)
                            .into(imvUser);*/

                    Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() +image))
                            .placeholder(R.drawable.shp_circle_gray_gradient).into(imvUser);
                }

                String response = User_WebHit_GET_getUserDetails.strResponseFinal;

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject jsonObject1 = jsonObject.getJSONObject("data");
                    JSONObject socialLinks = null;

                    if (jsonObject1.has("social_links") && !jsonObject1.isNull("social_links")) {
                        socialLinks = jsonObject1.getJSONObject("social_links");
                    }

                    if (socialLinks != null) {
                        String strInsta = "Not available";
                        String strLinkedIn = "Not available";
                        String strTwitter = "Not available";
                        String strTiktok = "Not available";

                        if (socialLinks.has("instagram")) {
                            strInsta = socialLinks.getString("instagram");
                        }
                        if (socialLinks.has("twitter")) {
                            strTwitter = socialLinks.getString("twitter");
                        }
                        if (socialLinks.has("tiktok")) {
                            strTiktok = socialLinks.getString("tiktok");
                        }
                        if (socialLinks.has("linkedin")) {
                            strLinkedIn = socialLinks.getString("linkedin");
                        }

                        txvInsta.setText(strInsta);
                        txvLinkedIn.setText(strTwitter);
                        txvTwitter.setText(strTiktok);
                        txvTiktok.setText(strLinkedIn);
                    } else {
                        txvInsta.setText("Not available");
                        txvLinkedIn.setText("Not available");
                        txvTwitter.setText("Not available");
                        txvTiktok.setText("Not available");
                    }


                    String response1 = User_WebHit_GET_getUserDetails.strResponseFinal;

                    JSONObject jsonObjectOther = new JSONObject(response1);
                    JSONObject data = jsonObjectOther.getJSONObject("data");
                    JSONObject otherQuestions = null;

                    if (jsonObject1.has("other_question_answer") && !jsonObject1.isNull("other_question_answer")) {
                        otherQuestions = data.getJSONObject("other_question_answer");


//                    String otherQuestions = Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getOther_question_answer();

                        if (otherQuestions != null) {


                            // Parse the JSON string into a JsonObject

                            JsonObject newJsonObj = JsonParser.parseString(otherQuestions.toString()).getAsJsonObject();

                            // Convert the JsonObject to a string array
                            String[] stringArray = new String[newJsonObj.size()];
                            int index = 0;

                            for (String key : newJsonObj.keySet()) {
                                String value = newJsonObj.get(key).getAsString();
                                stringArray[index++] = key + ": " + value;
                                DModel_QuestionAnswers dModelQuestionAnswers = new DModel_QuestionAnswers();
                                dModelQuestionAnswers.setQuestion(key);
                                dModelQuestionAnswers.setAnswer(value);
                                listQuestions.add(dModelQuestionAnswers);
                            }

                            if (profileQuestionsAdapter == null) {

                                profileQuestionsAdapter = new ProfileQuestionsAdapter(new IAdapterCallback() {
                                    @Override
                                    public void onAdapterEventFired(int eventId, int position) {
                                        switch (eventId) {

                                        }

                                    }
                                }, getActivity(), listQuestions);

                                LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                                rcvQuestions.setLayoutManager(layoutManager);
                                rcvQuestions.setAdapter(profileQuestionsAdapter);
                            } else
                                adapter.notifyDataSetChanged();

                            Log.d("LOG_C", "other questions answers " + stringArray.length);

                        }
                    }

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

                String interestTags = User_WebHit_GET_getUserDetails.responseObject.getData().getUserDetails().getInterestTags();

                if (interestTags != null && interestTags.length() > 0) {
                    List<String> tags = Arrays.asList(interestTags.split("\\s*,\\s*"));
                    Log.d("LOG_C", "before tags: " + interestTags);
                    Log.d("LOG_C", "after tags: " + tags.size());
                    for (int i = 0; i < tags.size(); i++) {
                        DModel_InterestTags dModel_interestTags = new DModel_InterestTags();
                        dModel_interestTags.setName(tags.get(i));
                        dModel_interestTags.setImage("");
                        dModel_interestTags.setSelected(true);
                        listData.add(dModel_interestTags);
                    }

                    if (adapter == null) {

                        adapter = new InterestTagsAdapter(new IAdapterCallback() {
                            @Override
                            public void onAdapterEventFired(int eventId, int position) {
                                switch (eventId) {

                                }

                            }
                        }, getActivity(), listData);

                        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false);
                        rcvInterestTags.setLayoutManager(layoutManager);
                        rcvInterestTags.setAdapter(adapter);
                    } else
                        adapter.notifyDataSetChanged();

                }


            } else {
                Log.d("LOG_C", "showGetUsersResults: else called");
            }

        } else {
//            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void navigateToTwitter(String userId) {
        try {
            getActivity().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("twitter://user?screen_name=" + userId)));
        } catch (Exception e) {
            getActivity().startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com/#!/" + userId)));
        }
    }

    void navigateToTiktok(String userId) {
        try{
            Intent intent = new Intent("com.zhiliaoapp.musically");
            startActivity(intent);
        }catch(ActivityNotFoundException e){
            //if the app doesn't exist do some stuff , like redirection to playstore.....
        }
    }

    void navigateToInsta(String userId) {
        Uri uri = Uri.parse("http://instagram.com/_u/"+userId);
        Intent likeIng = new Intent(Intent.ACTION_VIEW, uri);

        likeIng.setPackage("com.instagram.android");

        try {
            startActivity(likeIng);
        } catch (ActivityNotFoundException e) {
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("http://instagram.com/"+userId)));
        }
    }

    void navigateToLinkedIn(String userId) {
        Intent intent=null;
        try {
            getActivity().getPackageManager().getPackageInfo("com.linkedin.android", 0);
             intent = new Intent(Intent.ACTION_VIEW, Uri.parse("linkedin://profile/"+userId));
        }catch (Exception e) {

        }finally {
            startActivity(intent);
        }
    }

    void updateAdapter() {

    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        Log.d("LOG_C", "onHiddenChanged: is hidden: " + hidden);
        if (!isHidden()) {
            requestGetUser(strUserId);
        }
    }
}
