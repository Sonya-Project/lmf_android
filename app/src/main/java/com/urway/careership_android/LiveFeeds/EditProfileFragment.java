package com.urway.careership_android.LiveFeeds;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.flexbox.FlexDirection;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.JustifyContent;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.HomeAuxiliries.DModel_GeneralQuestions;
import com.urway.careership_android.HomeAuxiliries.InterestTagsAdapter;
import com.urway.careership_android.HomeAuxiliries.WebServices.DModel_InterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_viewInterestTags;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_addInterestTags;
import com.urway.careership_android.IntroAuxiliaries.WebServices.Intro_WebHit_GET_getListOfValues;
import com.urway.careership_android.LiveFeeds.WebServices.Connections_WebHit_GET_getInterestedUserProfile;
import com.urway.careership_android.LiveFeeds.WebServices.More_WebHit_GET_getProfile;
import com.urway.careership_android.LiveFeeds.WebServices.Profile_WebHit_GET_getGeneralQuestions;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Setting_WebHit_Post_updateProfile;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EditProfileFragment extends Fragment {
    Button btnUpdateProfile;
    TextView txvHeader, txvAbout, txvCurrentlyDo, getTxvCurrentlyLive;
    ImageView imvFilter;
    CircleImageView imvUser;
    RelativeLayout rlRightButton, rlBack, rlPanelInterests;

    LinearLayout llEditInterests, llAddQuestions;
    RelativeLayout rlConnectContainer;
    TextView txvName, txvCurrentlyLive, txvInsta, txvTwitter,
            txvLinkedIn, txvTiktok;
    RecyclerView rcvInterestTags;
    RecyclerView rcvQuestions;

    EditText edtInsta, edtTiktok, edtTwitter, edtLinkedIn, edtAbout, edtName, edtCurrentlyDo, edtCurrentlyLive;

    Spinner sprCurrentlyDo, sprCountry;
    String strCurrentlyDo, strCountry;
    InterestTagsAdapter adapter;
    DynamicQuestionsAdapter profileQuestionsAdapter;
    ArrayList<DModel_InterestTags> listData;
    ArrayList<DModel_QuestionAnswers> listQuestions;

    SelectQuestionsAdapter selectQuestionsAdapter;

    String userId = "";
    boolean isConnect = true;

    boolean isCardsEnded = false;
    boolean isApiCalling = false;
    private boolean isSwipeInProgress = false;

    String strInsta = "--";
    String strLinkedIn = "--";
    String strTwitter = "--";
    String strTiktok = "--";

    String strUserId = "";

    //Panel views
    RecyclerView rcvPanelInterestTags, rcvDynamicQuestions;
    Button btnPanelCancel, btnPanelSave, btnQuestionsCancel, btnQuestionsDone;

    RelativeLayout rlDynamicQuestionsContainer;
    InterestTagsAdapter interestPanelAdapter;
    ArrayList<DModel_InterestTags> listInterestTagsPanel;
    ArrayList<String> listTags;
    ArrayList<DModel_GeneralQuestions> listGeneralQuestions;

    InterestTagsAdapter interestTagsAdapterPanel;

    SlidingUpPanelLayout slidingUpPanelLayout;
    IBadgeUpdateListener iBadgeUpdateListener;
    ArrayList<String> listCountries;
    ArrayAdapter<String> arrayAdapter2;
    ArrayAdapter<String> arrayAdapter3;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_edit_profile, container, false);
        init();
        bindHeader(frg);
        bindViews(frg);
        requestGetValues();
        //requestGetProfile();
        requestGetGeneralQuestions();
        return frg;
    }

    void init() {
        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();

        iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);
        listData = new ArrayList<>();
        listQuestions = new ArrayList<>();
        listInterestTagsPanel = new ArrayList<>();
        listGeneralQuestions = new ArrayList<>();
        listTags = new ArrayList<>();
        Bundle bundle = this.getArguments();
        if (bundle != null) {
            strUserId = bundle.getString("key_user_id", "");
//            strUserId = "146";
        }
    }

    void bindHeader(View frg) {
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
//        imvUser = frg.findViewById(R.id.header_imv_user);
        rlRightButton = frg.findViewById(R.id.header_rl_right_button);
        rlBack = frg.findViewById(R.id.header_rl_back);
        imvFilter = frg.findViewById(R.id.frg_connect_imv_switch);

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            }
        });
    }


    void bindViews(View frg) {

        edtName = frg.findViewById(R.id.frg_edit_profile_edt_name);
        edtAbout = frg.findViewById(R.id.frg_edit_profile_edt_about);
        sprCurrentlyDo = frg.findViewById(R.id.frg_personalinfo_spr_currently_do);
        sprCountry = frg.findViewById(R.id.frg_personalinfo_spr_country);
        edtInsta = frg.findViewById(R.id.frg_edit_profile_edt_insta);
        edtTiktok = frg.findViewById(R.id.frg_edit_profile_edt_tiktok);
        edtTwitter = frg.findViewById(R.id.frg_edit_profile_edt_twitter);
        edtLinkedIn = frg.findViewById(R.id.frg_edit_profile_edt_linkedin);

        rcvInterestTags = frg.findViewById(R.id.frg_edit_profile_rcv_interests);
        rcvQuestions = frg.findViewById(R.id.frg_edit_profile_rcv_other_questions);

        llEditInterests = frg.findViewById(R.id.frg_edit_profile_ll_edit_interests);

        rlPanelInterests = frg.findViewById(R.id.fg_edit_profile_rl_panel_interests);
        rlDynamicQuestionsContainer = frg.findViewById(R.id.fg_edit_profile_rl_panel_questions);
        rcvPanelInterestTags = frg.findViewById(R.id.lay_panel_interests_rcv_interests);
        rcvDynamicQuestions = frg.findViewById(R.id.lay_panel_dynamic_questions_rcv_questions);
        btnPanelSave = frg.findViewById(R.id.lay_panel_interests_btn_save);
        btnPanelCancel = frg.findViewById(R.id.lay_panel_interests_btn_cancel);
        btnQuestionsCancel = frg.findViewById(R.id.lay_panel_dynamic_questions_btn_cancel);
        btnQuestionsDone = frg.findViewById(R.id.lay_panel_dynamic_questions_btn_done);
        btnUpdateProfile = frg.findViewById(R.id.frg_edit_profile_btn_update_profile);
        llAddQuestions = frg.findViewById(R.id.frg_edit_profile_ll_add_questions);

        btnUpdateProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                requestUpdateProfile();

            }
        });

        llAddQuestions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                rlPanelInterests.setVisibility(View.GONE);
                rlDynamicQuestionsContainer.setVisibility(View.VISIBLE);
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);

            }
        });

        btnPanelCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            }
        });
        btnQuestionsCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            }
        });

        btnQuestionsDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);

                if (listQuestions.size() > 0) {

                    listQuestions.clear();
                    for (int i = 0; i < listGeneralQuestions.size(); i++) {


                        if (listGeneralQuestions.get(i).isSelected()) {
                            Log.d("LOG_LMF", "onClick: called" + listGeneralQuestions.get(i).getQuestion());


                            DModel_QuestionAnswers dModelQuestionAnswers = new DModel_QuestionAnswers();
                            dModelQuestionAnswers.setQuestion(listGeneralQuestions.get(i).getQuestion());
                            dModelQuestionAnswers.setAnswer("");
                            listQuestions.add(dModelQuestionAnswers);
                        }

                        if (listQuestions.size() > 0) {
                            Log.d("LOG_LMF", "onClick: list questions" + listQuestions.size() + "");
                            profileQuestionsAdapter.notifyDataSetChanged();
                        }

                    }
                }
            }
        });

        btnPanelSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (listTags.size() > 0) {
                    requestAddTags();
                } else {
                    CustomToast.showToastMessage(getActivity(), "Please select your interested tags",
                            Toast.LENGTH_SHORT);
                }
            }
        });

        llEditInterests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rlPanelInterests.setVisibility(View.VISIBLE);
                rlDynamicQuestionsContainer.setVisibility(View.GONE);
                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);


            }
        });
        slidingUpPanelLayout = frg.findViewById(R.id.sliding_layout);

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

        ArrayList<String> listCurrentlyDo = new ArrayList<>();
        listCurrentlyDo.add("Work");
        listCurrentlyDo.add("Study");
        listCurrentlyDo.add("Looking for a Job");
        listCurrentlyDo.add("In between Jobs");
        listCurrentlyDo.add("Run my own business");
        listCurrentlyDo.add("Unemployed");
        listCurrentlyDo.add("Other");

        //strCurrentlyDo = "Work";


        arrayAdapter2 = new ArrayAdapter<String>(
                getActivity(),
                R.layout.spinner_list_item,
                listCurrentlyDo);
        sprCurrentlyDo.setAdapter(arrayAdapter2);


        sprCurrentlyDo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                strCurrentlyDo = listCurrentlyDo.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        sprCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                strCountry = listCountries.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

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

    public void requestViewInterestTags() {
//        showProgDialog();
        Home_WebHit_GET_viewInterestTags home_webHit_get_viewInterestTags = new Home_WebHit_GET_viewInterestTags();
        home_webHit_get_viewInterestTags.viewInterestTags(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showViewInterestTagsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showViewInterestTagsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showViewInterestTagsResults(boolean isSuccess, String strMsg) {
//        dismissProgDialog();
        if (isSuccess) {

            updateData();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateData() {
        if (Home_WebHit_GET_viewInterestTags.responseObject != null &&
                Home_WebHit_GET_viewInterestTags.responseObject.getData() != null &&
                Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags() != null &&
                Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().size() > 0) {

            for (int i = 0; i < Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().size(); i++) {
                String id = Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().get(i).getId() + "";
                String name = Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().get(i).getName() + "";
                String image = Home_WebHit_GET_viewInterestTags.responseObject.getData().getInterestTags().get(i).getImage() + "";

                DModel_InterestTags dModel_interestTags = new DModel_InterestTags();
                dModel_interestTags.setId(id);
                dModel_interestTags.setName(name);
                dModel_interestTags.setImage(image);

                boolean isFound = false;
                if (listData.size() > 0) {
                    for (int j = 0; j < listData.size(); j++) {
                        if (listData.get(j).getName().equalsIgnoreCase(name)) {
                            isFound = true;
                            dModel_interestTags.setSelected(true);
                            listTags.add(id);
                            break;
                        } else {

                        }
                    }
                }

                if (!isFound) {
                    dModel_interestTags.setSelected(false);
                }

                listInterestTagsPanel.add(dModel_interestTags);
            }
            if (interestTagsAdapterPanel == null) {

                interestTagsAdapterPanel = new InterestTagsAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {
                            case IAdapterCallback.EVENT_A:
                                if (listInterestTagsPanel.get(position).isSelected()) {
                                    listInterestTagsPanel.get(position).setSelected(false);

                                    for (int i = 0; i < listTags.size(); i++) {
                                        if (listTags.get(i).equalsIgnoreCase(listInterestTagsPanel.get(position).getId())) {
                                            listTags.remove(i);
                                            break;
                                        }
                                    }
                                } else {
                                    listInterestTagsPanel.get(position).setSelected(true);
                                    listTags.add(listInterestTagsPanel.get(position).getId());
                                }
                                Log.d("LOG_C", "onAdapterEventFired: " + listTags.toString());
                                interestTagsAdapterPanel.notifyDataSetChanged();
                                break;
                            default:
                                break;
                        }

                    }
                }, getActivity(), listInterestTagsPanel);

                FlexboxLayoutManager layoutManager = new FlexboxLayoutManager(getActivity());
                layoutManager.setFlexDirection(FlexDirection.ROW);
                layoutManager.setJustifyContent(JustifyContent.FLEX_START);
                rcvPanelInterestTags.setLayoutManager(layoutManager);

                rcvPanelInterestTags.setAdapter(interestTagsAdapterPanel);
            } else
                adapter.notifyDataSetChanged();

        }
    }

    public void requestGetGeneralQuestions() {
//        showProgDialog();
        Profile_WebHit_GET_getGeneralQuestions profileWebHitGetGetGeneralQuestions = new Profile_WebHit_GET_getGeneralQuestions();
        profileWebHitGetGetGeneralQuestions.getGeneralQuestions(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showGeneralQuestionResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showGeneralQuestionResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showGeneralQuestionResults(boolean isSuccess, String strMsg) {
//        dismissProgDialog();
        if (isSuccess) {

            if (Profile_WebHit_GET_getGeneralQuestions.responseObject != null &&
                    Profile_WebHit_GET_getGeneralQuestions.responseObject.getData() != null &&
                    Profile_WebHit_GET_getGeneralQuestions.responseObject.getData().size() > 0) {

                for (int i = 0; i < Profile_WebHit_GET_getGeneralQuestions.responseObject.getData().size(); i++) {

                    DModel_GeneralQuestions dModelGeneralQuestions = new DModel_GeneralQuestions();
                    dModelGeneralQuestions.setQuestion(Profile_WebHit_GET_getGeneralQuestions.responseObject.getData().get(i).getQuestion());

                    listGeneralQuestions.add(dModelGeneralQuestions);
                }

                if (listGeneralQuestions.size() > 0) {
                    selectQuestionsAdapter = new SelectQuestionsAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId) {
                                case IAdapterCallback.EVENT_A:

                                    if (listGeneralQuestions.get(position).isSelected()) {
                                        listGeneralQuestions.get(position).setSelected(false);
                                    } else {
                                        listGeneralQuestions.get(position).setSelected(true);
                                    }
                                    selectQuestionsAdapter.notifyDataSetChanged();
//
//                                    for (int i = 0; i < listGeneralQuestions.size(); i++) {
//
//                                        if(listGeneralQuestions.get(i).isSelected()){
//
//                                            for (int j=0; j< listQuestions.size(); j++){
//
//                                                if(listGeneralQuestions.get(i).getQuestion().equalsIgnoreCase(listQuestions.get(j).getQuestion())){
//
//                                                    //already present
//                                                }else {
//                                                    DModel_QuestionAnswers dModelQuestionAnswers = new DModel_QuestionAnswers();
//                                                    dModelQuestionAnswers.setQuestion(listGeneralQuestions.get(i).getQuestion());
//                                                    dModelQuestionAnswers.setAnswer("");
//
//                                                    listQuestions.add(dModelQuestionAnswers);
//                                                }
//                                            }
//                                        }
//                                    }
//
//                                    if (profileQuestionsAdapter != null)
//                                        profileQuestionsAdapter.notifyDataSetChanged();
//                                    slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
////                                    if (isFound) {
////                                        CustomToast.showToastMessage(getActivity(), "Question already exist in your profile. Please select a different question",
////                                                Toast.LENGTH_LONG);
////                                    } else {
////
////
////                                    }
                                    break;
                                default:
                                    break;
                            }
                        }
                    }, getActivity(), listGeneralQuestions);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                    rcvDynamicQuestions.setAdapter(selectQuestionsAdapter);
                    rcvDynamicQuestions.setLayoutManager(linearLayoutManager);
                }

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    void requestAddTags() {
        showProgDialog();
        Home_WebHit_Post_addInterestTags home_webHit_post_addInterestTags = new Home_WebHit_Post_addInterestTags();
        home_webHit_post_addInterestTags.addTags(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddTagsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddTagsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, getActivity(), listTags);
    }

    void showAddTagsResults(boolean isSuccess, String strMSg) {
        dismissProgDialog();
        if (isSuccess) {
            CustomToast.showToastMessage(getActivity(), "Interest Tags Updated", Toast.LENGTH_SHORT);
            AppConfig.getInstance().mUser.interestTags = "added";
            AppConfig.getInstance().saveUserProfile();

            slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);

        } else {
            CustomToast.showToastMessage(getActivity(), strMSg, Toast.LENGTH_SHORT);
        }
    }

    public void requestGetProfile() {
        // showProgDialog();
        More_WebHit_GET_getProfile moreWebHitGetGetProfile = new More_WebHit_GET_getProfile();
        moreWebHitGetGetProfile.getMyProfile(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showGetProfileResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showGetProfileResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showGetProfileResults(boolean isSuccess, String strMsg) {
        // dismissProgDialog();
        if (isSuccess) {

            if (More_WebHit_GET_getProfile.responseObject != null &&
                    More_WebHit_GET_getProfile.responseObject.getData() != null) {


                if (More_WebHit_GET_getProfile.responseObject.getData().getFull_name() != null &&
                        More_WebHit_GET_getProfile.responseObject.getData().getFull_name().length() > 0) {
                    edtName.setText(More_WebHit_GET_getProfile.responseObject.getData().getFull_name());
                }

                if (More_WebHit_GET_getProfile.responseObject.getData().getAbout() != null &&
                        More_WebHit_GET_getProfile.responseObject.getData().getAbout().length() > 0) {
                    edtAbout.setText(More_WebHit_GET_getProfile.responseObject.getData().getAbout());
                }

                if (More_WebHit_GET_getProfile.responseObject.getData().getCurrently_do() != null &&
                        More_WebHit_GET_getProfile.responseObject.getData().getCurrently_do().length() > 0) {
                    //edtCurrentlyDo.setText(More_WebHit_GET_getProfile.responseObject.getData().getCurrently_do());
                    strCurrentlyDo = More_WebHit_GET_getProfile.responseObject.getData().getCurrently_do();
                    if (strCurrentlyDo != null) {
                        int spinnerPosition = arrayAdapter2.getPosition(strCurrentlyDo);
                        sprCurrentlyDo.setSelection(spinnerPosition);
                    }
                }

                if (More_WebHit_GET_getProfile.responseObject.getData().getNationality() != null &&
                        More_WebHit_GET_getProfile.responseObject.getData().getNationality().length() > 0) {
                    // edtCurrentlyLive.setText(More_WebHit_GET_getProfile.responseObject.getData().getNationality());
                    strCountry = More_WebHit_GET_getProfile.responseObject.getData().getNationality();
                    if (strCountry != null) {
                        int spinnerPosition = arrayAdapter3.getPosition(strCountry);
                        sprCountry.setSelection(spinnerPosition);
                    }
                }

                String response = More_WebHit_GET_getProfile.strResponseFinal;

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONObject jsonObject1 = jsonObject.getJSONObject("data");
                    JSONObject socialLinks = null;

                    if (jsonObject1.has("social_links") && !jsonObject1.isNull("social_links")) {
                        socialLinks = jsonObject1.getJSONObject("social_links");
                    }

                    if (socialLinks != null) {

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

                        edtInsta.setText(strInsta);
                        edtTwitter.setText(strTwitter);
                        edtTiktok.setText(strTiktok);
                        edtLinkedIn.setText(strLinkedIn);
                    }

                    JSONObject jsonObjectOther = new JSONObject(response);
                    JSONObject data = jsonObjectOther.getJSONObject("data");
                    JSONObject otherQuestions = null;
                    if (data.has("other_question_answer") && !data.isNull("other_question_answer"))
                        otherQuestions = data.getJSONObject("other_question_answer");
//                    String otherQuestions = Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getOther_question_answer();


//                    String otherQuestions = Connections_WebHit_GET_getInterestedUserProfile.responseObject.getData().getOther_question_answer();

                    if (otherQuestions != null) {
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

                            profileQuestionsAdapter = new DynamicQuestionsAdapter(new IAdapterCallback() {
                                @Override
                                public void onAdapterEventFired(int eventId, int position) {
                                    switch (eventId) {
                                        case IAdapterCallback.EVENT_A:
                                            Log.d("LOG_C", "onAdapterEventFired: clicked: " + position + "");
                                            listQuestions.remove(position);
                                            if (profileQuestionsAdapter != null) {
                                                profileQuestionsAdapter.notifyDataSetChanged();
                                            }
                                            break;
                                        default:
                                            break;
                                    }
                                }
                            }, getActivity(), listQuestions);

                            LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                            rcvQuestions.setLayoutManager(layoutManager);
                            rcvQuestions.setAdapter(profileQuestionsAdapter);
                        } else
                            adapter.notifyDataSetChanged();

                        Log.d("LOG_C", "other questions answers " + stringArray.length);

                    } else {
                        profileQuestionsAdapter = new DynamicQuestionsAdapter(new IAdapterCallback() {
                            @Override
                            public void onAdapterEventFired(int eventId, int position) {
                                switch (eventId) {
                                    case IAdapterCallback.EVENT_A:
                                        Log.d("LOG_C", "onAdapterEventFired: clicked: " + position + "");
                                        listQuestions.remove(position);
                                        if (profileQuestionsAdapter != null) {
                                            profileQuestionsAdapter.notifyDataSetChanged();
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            }
                        }, getActivity(), listQuestions);

                        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
                        rcvQuestions.setLayoutManager(layoutManager);
                        rcvQuestions.setAdapter(profileQuestionsAdapter);
                    }

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }


                if (More_WebHit_GET_getProfile.responseObject.getData().getUserInterestTags() != null &&
                        More_WebHit_GET_getProfile.responseObject.getData().getUserInterestTags().size() > 0) {

                    Log.d("LOG_C", "my profile tags size: " + More_WebHit_GET_getProfile.responseObject.getData().getUserInterestTags().size() + "");

                    for (int i = 0; i < More_WebHit_GET_getProfile.responseObject.getData().getUserInterestTags().size(); i++) {
                        DModel_InterestTags dModel_interestTags = new DModel_InterestTags();
                        dModel_interestTags.setId(More_WebHit_GET_getProfile.responseObject.getData().getUserInterestTags().get(i).getInterest_tag().getId() + "");
                        dModel_interestTags.setName(More_WebHit_GET_getProfile.responseObject.getData().getUserInterestTags().get(i).getInterest_tag().getName() + "");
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


                requestViewInterestTags();

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestUpdateProfile() {

        JSONObject socialLinks = new JSONObject();

        String strInsta = edtInsta.getText().toString();
        String strLinkedIn = edtLinkedIn.getText().toString();
        String strTiktok = edtTiktok.getText().toString();
        String strTwitter = edtTwitter.getText().toString();
        try {
            if (strInsta != null && strInsta.length() > 0 &&
                    !strInsta.equalsIgnoreCase("--")) {
                socialLinks.put("instagram", strInsta);
            }
            if (strTiktok != null && strTiktok.length() > 0 &&
                    !strTiktok.equalsIgnoreCase("--")) {
                socialLinks.put("tiktok", strTiktok);
            }

            if (strTwitter != null && strTwitter.length() > 0 &&
                    !strTwitter.equalsIgnoreCase("--")) {
                socialLinks.put("twitter", strTwitter);
            }
            if (strLinkedIn != null && strLinkedIn.length() > 0 &&
                    !strLinkedIn.equalsIgnoreCase("--")) {
                socialLinks.put("linkedin", strLinkedIn);
            }

            if (socialLinks.has("instagram") || socialLinks.has("tiktok")
                    || socialLinks.has("twitter") || socialLinks.has("linkedin")) {

            } else {
                socialLinks = null;
            }

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        JSONObject otherQuestionAnswers = new JSONObject();
        boolean isAnyAnswerMissing = false;
        try {
            if (listQuestions.size() > 0) {
                for (int i = 0; i < listQuestions.size(); i++) {
                    String strQuestion = listQuestions.get(i).getQuestion();
                    String strAnswer = listQuestions.get(i).getAnswer();

                    if (strAnswer != null && strAnswer.length() > 0) {
                        otherQuestionAnswers.put(strQuestion, strAnswer);
                    } else {
                        isAnyAnswerMissing = true;
                        CustomToast.showToastMessage(getActivity(), "Please add answers to all of your selected questions",
                                Toast.LENGTH_LONG);
                        break;
                    }
                }
            } else {
                otherQuestionAnswers = null;
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        if (!isAnyAnswerMissing) {

            showProgDialog();
            Setting_WebHit_Post_updateProfile setting_webHit_post_updateProfile = new Setting_WebHit_Post_updateProfile();
            setting_webHit_post_updateProfile.updateProfile(new IWebCallback() {
                                                                @Override
                                                                public void onWebResult(boolean isSuccess, String strMsg) {
                                                                    showUpdateProfileResults(isSuccess, strMsg);
                                                                }

                                                                @Override
                                                                public void onWebException(Exception ex) {
                                                                    showUpdateProfileResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
                                                                }
                                                            }, edtName.getText().toString(), "", socialLinks, otherQuestionAnswers,
                    edtAbout.getText().toString(), "", "", strCurrentlyDo, strCountry, "", "",
                    null);
        }
    }

    void showUpdateProfileResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            CustomToast.showToastMessage(getActivity(), "Profile Updated Successfully", Toast.LENGTH_SHORT);
            if (getActivity() != null)
                getActivity().getSupportFragmentManager().popBackStack();

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateAdapter() {

    }

    public void requestGetValues() {
        showProgDialog();
        Intro_WebHit_GET_getListOfValues setting_webHit_post_updateProfile = new Intro_WebHit_GET_getListOfValues();
        setting_webHit_post_updateProfile.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showGetValuesResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showGetValuesResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    void showGetValuesResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Intro_WebHit_GET_getListOfValues.responseObject != null &&
                    Intro_WebHit_GET_getListOfValues.responseObject.getData() != null &&
                    Intro_WebHit_GET_getListOfValues.responseObject.getData().size() > 0) {
                listCountries = new ArrayList<>();

                for (int i = 0; i < Intro_WebHit_GET_getListOfValues.responseObject.getData().size(); i++) {
                    String type = Intro_WebHit_GET_getListOfValues.responseObject.getData().get(i).getType();
                    if (type.equalsIgnoreCase("country")) {
                        listCountries.add(Intro_WebHit_GET_getListOfValues.responseObject.getData().get(i).getValues());

                    }
                }

                arrayAdapter3 = new ArrayAdapter<String>(
                        getActivity(),
                        R.layout.spinner_list_item,
                        listCountries);
                sprCountry.setAdapter(arrayAdapter3);
            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
        requestGetProfile();
    }

}
