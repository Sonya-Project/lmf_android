package com.urway.careership_android.MoreAuxiliaries;

import android.Manifest;
import android.app.Dialog;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.appbroker.roundedimageview.RoundedImageView;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ConnectAuxiliries.DModelSuggestions;
import com.urway.careership_android.HomeAuxiliries.CardStackAdapter;
import com.urway.careership_android.HomeAuxiliries.DModel_CardStack;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_defaults;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_GET_getInterestBaseUsers;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_sendConnectRequest;
import com.urway.careership_android.LiveFeeds.ChatFragment;
import com.urway.careership_android.LiveFeeds.ConnectionsAdapter;
import com.urway.careership_android.LiveFeeds.DModel_Connections;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
import com.urway.careership_android.LiveFeeds.WebServices.Connections_WebHit_GET_getAllConnectedUsers;
import com.urway.careership_android.MoreAuxiliaries.WebServices.Community_WebHit_GET_getCommunityUsers;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.ExpandableHeightGridView;
import com.urway.careership_android.Utils.GPSTracker;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;
import com.yuyakaido.android.cardstackview.CardStackLayoutManager;
import com.yuyakaido.android.cardstackview.CardStackListener;
import com.yuyakaido.android.cardstackview.CardStackView;
import com.yuyakaido.android.cardstackview.Direction;

import java.util.ArrayList;

public class CommunityFragment extends Fragment {
    ExpandableHeightGridView lsvSuggestions;

    TextView txvNoData;
    TextView txvHeader;
    ImageView imvFilter;
    RoundedImageView imvUser;
    RelativeLayout rlRightButton;
    RelativeLayout rlConnectContainer;
    ExpandableHeightGridView rcvConnections;
    Button btnLater, btnConnect;
    ArrayList<DModelSuggestions> listData;
    ArrayList<DModel_CardStack> listUsers;
    ArrayList<DModel_Connections> listConnections;

    EditText edtSearch;

    CardStackView cardStackView;
    CommunityAdapter connectionsAdapter;

    CardStackLayoutManager cardStackLayoutManager;

    String userId = "";
    boolean isConnect = true;
    ProgressBar progressBar;

    boolean isCardsEnded = false;
    boolean isApiCalling = false;
    private boolean isSwipeInProgress = false;
    IBadgeUpdateListener iBadgeUpdateListener;

    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_community, container, false);
        init();
        bindViews(frg);

        requestAllConnections("", true);

        return frg;
    }

    void init() {
        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();

        iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
        listData = new ArrayList<>();
        listUsers = new ArrayList<>();
        listConnections = new ArrayList<>();
    }

    void bindHeader(View frg) {
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
        imvUser = frg.findViewById(R.id.header_imv_user);
        rlRightButton = frg.findViewById(R.id.header_rl_right_button);
        imvFilter = frg.findViewById(R.id.frg_connect_imv_switch);

        rlRightButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (isConnect) {

                    isConnect = false;
                    imvFilter.setImageResource(R.drawable.ic_list_view);
                    txvHeader.setText("Connections");
                    rlConnectContainer.setVisibility(View.GONE);
                    rcvConnections.setVisibility(View.VISIBLE);

                    requestAllConnections("", true);

                } else {
                    isConnect = true;
                    imvFilter.setImageResource(R.drawable.ic_card_view);
                    txvHeader.setText("Build Your Network");
                    rlConnectContainer.setVisibility(View.VISIBLE);
                    rcvConnections.setVisibility(View.VISIBLE);


                }

            }
        });

        imvUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                getActivity().getSupportFragmentManager().popBackStack();
            }
        });




    }


    void bindViews(View frg) {


        rlConnectContainer = frg.findViewById(R.id.frg_live_rl_connect_container);
        rcvConnections = frg.findViewById(R.id.frg_live_rcv_connections);
        lsvSuggestions = frg.findViewById(R.id.frg_connect_lsv_suggestions);
        edtSearch = frg.findViewById(R.id.frg_signup_edt_name);
        progressBar = frg.findViewById(R.id.frg_community_progressbar_small);

        txvNoData = frg.findViewById(R.id.frg_live_feeds_txv_no_data);

        btnConnect = frg.findViewById(R.id.frg_live_feeds_btn_connect);
        btnLater = frg.findViewById(R.id.frg_live_feeds_btn_maybe_later);

        bindHeader(frg);

        cardStackView = frg.findViewById(R.id.cardStackView);

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

                if (s.toString().length() > 0) {
                    if (!isApiCalling) {

                        requestAllConnections(s.toString(), false);

                    } else {

                    }
                } else {
                    requestAllConnections("", false);
                }


            }
        });

        cardStackLayoutManager = new CardStackLayoutManager(getActivity(), new CardStackListener() {
            @Override
            public void onCardDragging(Direction direction, float ratio) {

            }

            @Override
            public void onCardSwiped(Direction direction) {

                Log.d("LOG_C", "onCardSwiped: called" + direction.toString());

                if (isCardsEnded) {
                    btnConnect.setVisibility(View.GONE);
                    btnLater.setVisibility(View.GONE);
                    txvNoData.setVisibility(View.VISIBLE);
                }

//                if(direction.toString().equalsIgnoreCase("Right") && !isApiCalling){
//
//
//                        isApiCalling = true;
//                        requestConnectUser();
//
//                }
            }

            @Override
            public void onCardRewound() {
                Log.d("LOG_C", "onCardRewound: ");

            }

            @Override
            public void onCardCanceled() {

                Log.d("LOG_C", "onCardCanceled: ");

            }

            @Override
            public void onCardAppeared(View view, int position) {
                if (listUsers.size() > 0) {
                    userId = listUsers.get(position).getId();
                    Log.d("LOG_C", "onCardAppeared position: " + position);

                    if (position == listUsers.size() - 1) {
                        isCardsEnded = true;
                    }
                }

            }

            @Override
            public void onCardDisappeared(View view, int position) {

            }
        });


        btnConnect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requestConnectUser("");

            }
        });

        btnLater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                cardStackView.swipe();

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

    public void requestDefaukts() {

        Home_WebHit_GET_defaults home_webHit_get_defaults = new Home_WebHit_GET_defaults();
        home_webHit_get_defaults.getHome(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showDefaultsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showDefaultsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        });
    }

    public void showDefaultsResults(boolean isSuccess, String strMsg) {

        if (isSuccess) {

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    public void requestGetUsers(Location location) {
        showProgDialog();
        Home_WebHit_GET_getInterestBaseUsers homeWebHitGetGetInterestBaseUsers = new Home_WebHit_GET_getInterestBaseUsers();
        homeWebHitGetGetInterestBaseUsers.viewInterestTags(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showGetUsersResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showGetUsersResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, location);
    }

    void showGetUsersResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Home_WebHit_GET_getInterestBaseUsers.responseObject != null &&
                    Home_WebHit_GET_getInterestBaseUsers.responseObject.getData() != null &&
                    Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers() != null &&
                    Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().size() > 0) {

                Log.d("LOG_C", "showGetUsersResults: called");

                if (listUsers.size() > 0) {
                    listUsers.clear();
                    listUsers = new ArrayList<>();
                }


                for (int i = 0; i < Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().size(); i++) {

                    String id = Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().get(i).getUser_id() + "";
                    String name = Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().get(i).getFull_name();
                    String nationality = Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().get(i).getNationality();
                    String job = Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().get(i).getCurrently_do();
                    String tags = Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().get(i).getInterestTags();
                    String image = Home_WebHit_GET_getInterestBaseUsers.responseObject.getData().getInterestBaseUsers().get(i).getImage();

                    DModel_CardStack dModelCardStack = new DModel_CardStack();
                    dModelCardStack.setId(id);
                    dModelCardStack.setName(name);
                    dModelCardStack.setLocation(nationality);
                    dModelCardStack.setJob(job);
                    dModelCardStack.setTags(tags);
                    dModelCardStack.setImage(image);

                    listUsers.add(dModelCardStack);
                }

                CardStackAdapter adapter = new CardStackAdapter(new IAdapterCallback() {
                    @Override
                    public void onAdapterEventFired(int eventId, int position) {
                        switch (eventId) {
                            case IAdapterCallback.EVENT_A:

                                navToUserProfileFragment(listUsers.get(position).getId() + "", false);

                                break;
                            default:
                                break;
                        }

                    }
                }, getActivity(), listUsers);
                cardStackView.setLayoutManager(cardStackLayoutManager);
                cardStackView.setAdapter(adapter);
            } else {
                Log.d("LOG_C", "showGetUsersResults: else called");
            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    private void navToUserProfileFragment(String _id, boolean isMyProfile) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new UserProfileFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        bundle.putBoolean("key_is_my_profile", isMyProfile);
        bundle.putBoolean("key_is_mentor", false);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserProfileFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToChatFragment(String _id) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ChatFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserChatFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserChatFragment);
        ft.hide(this);
        ft.commit();
    }


    public void requestAllConnections(String _search, boolean isShowProgress) {
        isApiCalling = true;
        if (isShowProgress)
            showProgDialog();

        if(_search.length()>0){
            progressBar.setVisibility(View.VISIBLE);
        }
        Community_WebHit_GET_getCommunityUsers homeWebHitGetGetInterestBaseUsers = new Community_WebHit_GET_getCommunityUsers();
        homeWebHitGetGetInterestBaseUsers.getAllConnectedUsers(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAllConnectionResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAllConnectionResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, _search);
    }

    void showAllConnectionResults(boolean isSuccess, String strMsg) {
        isApiCalling = false;
        progressBar.setVisibility(View.GONE);
        dismissProgDialog();
        if (isSuccess) {
            if (Community_WebHit_GET_getCommunityUsers.responseObject != null &&
                    Community_WebHit_GET_getCommunityUsers.responseObject.getData() != null &&
                    Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers() != null) {

                Log.d("LOG_C", "showGetUsersResults: called");

                if (listConnections.size() > 0) {
                    listConnections.clear();
                    listConnections = new ArrayList<>();
                }

                for (int i = 0; i < Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().size(); i++) {

//                    if (Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i) != null) {
                    String id = Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i).getId() + "";
                    String name = Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i).getFull_name();
                    String image = Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i).getImage();
                    String currentlyDo = Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i).getCurrently_do();
                    String requestSend = Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i).getIsConnectRequestSend();
                    String status ="pending";
                    if(Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i).getUserToConnectRequest()!=null){
                         status = Community_WebHit_GET_getCommunityUsers.responseObject.getData().getUsers().get(i).getUserToConnectRequest().getStatus();

                    }
                    boolean isRequestSent = false;
                    if (requestSend.equals("no")) {
                        isRequestSent = false;
                    } else {
                        isRequestSent = true;
                    }

                    DModel_Connections dModelCardStack = new DModel_Connections();
                    dModelCardStack.setId(id);
                    dModelCardStack.setName(name);
                    dModelCardStack.setDescription(currentlyDo);
                    dModelCardStack.setImage(image);
                    dModelCardStack.setRequestSent(isRequestSent);
                    dModelCardStack.setStatus(status);

                    listConnections.add(dModelCardStack);
//                    }

                }

                Log.d("LOG_C", "community users count : " + listConnections.size() + "");


//                if (connectionsAdapter == null) {
                    connectionsAdapter = new CommunityAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId) {
                                case IAdapterCallback.EVENT_A:
                                    requestConnectUser(listConnections.get(position).getId()+"");
                                    break;
                                case IAdapterCallback.EVENT_B:
                                    navToChatFragment(listConnections.get(position).getId() + "");
                                    break;
                                case IAdapterCallback.EVENT_C:
                                    navToUserProfileFragment(listConnections.get(position).getId() + "",false);
                                    break;
                                default:
                                    break;
                            }
                        }
                    }, getActivity(), listConnections, false);
                    rcvConnections.setAdapter(connectionsAdapter);
//                rcvConnections.setExpanded(true);

//                } else {
//                    connectionsAdapter.notifyDataSetChanged();
//
//                }

            } else {
                Log.d("LOG_C", "showGetUsersResults: else called");
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    void updateAdapter() {

    }

    public void requestConnectUser(String userId) {

        showProgDialog();
        Home_WebHit_Post_sendConnectRequest homeWebHitPostSendConnectRequest = new Home_WebHit_Post_sendConnectRequest();
        homeWebHitPostSendConnectRequest.sendConnectRequest(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showsendConnectResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showsendConnectResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, userId);
    }


    void showsendConnectResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Home_WebHit_Post_sendConnectRequest.responseObject != null) {

              requestAllConnections("",true);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(getActivity(),
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(getActivity(),
                    Manifest.permission.ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
//                new AlertDialog.Builder(this)
//                        .setTitle(R.string.title_location_permission)
//                        .setMessage(R.string.text_location_permission)
//                        .setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
//                            @Override
//                            public void onClick(DialogInterface dialogInterface, int i) {
//                                //Prompt the user once explanation has been shown
//                                ActivityCompat.requestPermissions(MainActivity.this,
//                                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
//                                        MY_PERMISSIONS_REQUEST_LOCATION);
//                            }
//                        })
//                        .create()
//                        .show();

                ActivityCompat.requestPermissions(getActivity(),
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);


            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(getActivity(),
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {
        switch (requestCode) {
            case MY_PERMISSIONS_REQUEST_LOCATION: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                    // permission was granted, yay! Do the
                    // location-related task you need to do.
                    if (ContextCompat.checkSelfPermission(getActivity(),
                            Manifest.permission.ACCESS_FINE_LOCATION)
                            == PackageManager.PERMISSION_GRANTED) {

                        //Request location updates:
                        double latitude = GPSTracker.getInstance(getActivity()).getLatitude();
                        double longitude = GPSTracker.getInstance(getActivity()).getLongitude();

                        Log.d("LOG_C", "latitude : " + latitude + "");
                    }

                } else {

                    // permission denied, boo! Disable the
                    // functionality that depends on this permission.

                }
                return;
            }

        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
            iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();

            iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
        }
    }
}
