package com.urway.careership_android;

import static com.urway.careership_android.Utils.FileUtil.getFileFromUri;

import static io.socket.client.Socket.EVENT_CONNECT;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import android.os.Handler;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;


import com.github.dhaval2404.imagepicker.ImagePicker;
import com.urway.careership_android.ActivitesAuxiliries.ActivityFragment;
import com.urway.careership_android.ChatAuxiliries.ChatListFragment;
import com.urway.careership_android.ConnectAuxiliries.ConnectFragment;
import com.urway.careership_android.HomeAuxiliries.HomeFragment;
import com.urway.careership_android.HomeAuxiliries.InterestTagsFragment;
import com.urway.careership_android.HomeAuxiliries.SubscriptionPlansFragment;
import com.urway.careership_android.HomeAuxiliries.VerifyIdentityFragment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Home_WebHit_Post_updateToken;
import com.urway.careership_android.IntroAuxiliaries.IntroViewPagerFragment;
import com.urway.careership_android.LiveFeeds.ChatFragment;
import com.urway.careership_android.LiveFeeds.LiveFeedsFragment;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
import com.urway.careership_android.MoreAuxiliaries.MoreFragment;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;
import com.urway.careership_android.Utils.LocaleHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;

//import static io.socket.client.Manager.EVENT_CONNECT_ERROR;
import static io.socket.client.Socket.EVENT_CONNECT;
//import static io.socket.client.Socket.EVENT_CONNECTING;
import static io.socket.client.Socket.EVENT_DISCONNECT;
//import static io.socket.client.Socket.EVENT_RECONNECTING;

import io.socket.emitter.Emitter;

/**
 * Created by bilalahmed on 10/05/2018.
 * bilalahmed.cs@live.com
 */

public class MainActivity extends AppCompatActivity implements View.OnClickListener,
        IBadgeUpdateListener {

    private final byte NUM_BOTTOM_TABS = 5;
    private final byte NUM_SECONDARY_TABS = 2;

    private final byte BOTTO_TAB_HOME = 0;
    private final byte BOTTOM_TAB_CONNECT = 1;
    private final byte BOTTOM_TAB_LIVEFEEDS = 2;
    private final byte BOTTOM_TAB_ACTIVITIES = 3;
    private final byte BOTTOM_TAB_MORE = 4;
    private final byte BOTTOM_HOME_SECONDARY_ITEM = -1;
    RelativeLayout rlBadge;


    private Dialog progressDialog;

    private RelativeLayout rlToolbar;
    private LinearLayout llBack, llCart, llCancel, llDelete;
    private TextView txvTitle, txvCntrCart, txvStatus;

    private CheckBox arrchbBottomTab[];
    private TextView arrtxvBottomTab[];
    private LinearLayout arrllBottomTab[];
    private LinearLayout llConvert;
    private RelativeLayout rlAddNewLoan;
    private RelativeLayout rlBottomTabContainer;
    private View vewBottomPlaceholder;
    private int colorBtabOn, colorBtabOff;

    private FragmentTransaction mFragTransctn;
    private FragmentManager mFragMgr;

    private boolean wasNavedToNotifications;

    private int bottomTabState;

    double mLocalCurrencyValue = 0;
    double mConvertedValue = 0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppConfig.getInstance().performLangCheck(getWindow());
        AppConfig.getInstance().regulateFontScale(getResources().getConfiguration(), getBaseContext());
        setContentView(R.layout.activity_main);

        //insitialize paystack sdk
//        PaystackSdk.setPublicKey("sk_test_b2df9a6198a50a55801582a99d9b1c6fefdbc3e4");
//        PaystackSdk.initialize(getApplicationContext());

//        if (!AppConfig.getInstance().isCommingFromSplash) {
//            //If not coming from splash, redirect to splash
//            Intent intent = new Intent(this,
//                    IntroActivity.class);
//            //Assign extras from FCM based pending intent
//            if (getIntent().getExtras() != null)
//                intent.putExtras(getIntent().getExtras());
//
//            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
//            startActivity(intent);
//            this.overridePendingTransition(0, 0);
//            this.finish();//Not required in the backstack
//        } else {
        setToolbar();
        setBottomTabBar();
        initData();
//            AppConfig.getInstance().loadUserProfile();
//
        Log.d("LOG_C", "interest tags home: " + AppConfig.getInstance().mUser.interestTags);
        if (AppConfig.getInstance().mUser.interestTags.length() > 0) {
            navToLiveFeedFragment();
//            setFirstFragment();
//            navToIntroViewPagerFragment();
        } else
            navToIntroViewPagerFragment();
//        }


//        AppConfig.getInstance().tfAppDefault = txvTitle.getTypeface();//Needs to be updated after language switch

        requestUpdateToken();
        Bundle bundle = this.getIntent().getExtras();
        if (bundle != null) {
            if (bundle.containsKey("key_notif_type")) {

                String type = bundle.getString("key_notif_type");
                if (type.equalsIgnoreCase("chat")) {

                    navToChatListFragment();
                }
            }
        }

    }

    void requestUpdateToken() {
        Home_WebHit_Post_updateToken homeWebHitPostUpdateToken = new Home_WebHit_Post_updateToken();
        homeWebHitPostUpdateToken.updateToken(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {

            }

            @Override
            public void onWebException(Exception ex) {

            }
        });
    }

    @Override
    protected void attachBaseContext(final Context baseContext) {
        //Handle custom font settings and screen size
        super.attachBaseContext(LocaleHelper.wrap(AppConfig.getInstance().regulateDisplayScale(baseContext),
                new Locale(AppConfig.getInstance().getCurrentLang())));
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onStart() {
        super.onStart();
        AppConfig.getInstance().isAppRunnig = true;
    }


    private void manageSocketConnection() {


        if (AppConfig.getInstance().isSocketConnected()) {
            Log.d("SOCKETCONECION", "is socket connected true called");
//            registerListeners();
            //Do nothing
        } else if (!AppConfig.getInstance().isConnecting) {

            AppConfig.getInstance().configureSocketIOWeakRequest();

            //Register Socket Listeners
            regSocketConnect();
//            regSocketConnecting();
            regSocketReConnecting();
//            regSocketConnectError();
            regSocketDisconnect();

            AppConfig.getInstance().connectSocket(AppConfig.getInstance().isHandShaked);

//            }
        }
    }


    private void regSocketConnect() {

//        AppConfig.getInstance().mSocket.off(EVENT_CONNECT);
        AppConfig.getInstance().mSocket.on(EVENT_CONNECT, new Emitter.Listener() {
            @Override
            public void call(Object... args) {

                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Log.d("SOCKETCONECION", "run: connect called " + AppConfig.getInstance().isSocketConnected());


                    }
                });

                AppConfig.getInstance().isHandShaked = true;
                AppConfig.getInstance().isConnecting = false;
            }
        });
    }

//    private void regSocketConnecting() {
//
//        AppConfig.getInstance().mSocket.off(EVENT_CONNECTING);
//        AppConfig.getInstance().mSocket.on(EVENT_CONNECTING, new Emitter.Listener() {
//            @Override
//            public void call(Object... args) {
//                Log.d("SOCKETCONECION", "connecting called........");
//
//                AppConfig.getInstance().isConnecting = true;
//            }
//        });
//    }

    private void regSocketReConnecting() {

//        AppConfig.getInstance().mSocket.off("reconnect");
        AppConfig.getInstance().mSocket.on("reconnect", new Emitter.Listener() {
            @Override
            public void call(Object... args) {
                Log.d("SOCKETCONECION", "reconnect called");
                AppConfig.getInstance().isConnecting = true;
            }
        });
    }

//    private void regSocketConnectError() {
//        AppConfig.getInstance().mSocket.off(EVENT_CONNECT_ERROR);
//        AppConfig.getInstance().mSocket.on(EVENT_CONNECT_ERROR, new Emitter.Listener() {
//            @Override
//            public void call(Object... args) {
//                Log.d("SOCKETCONECION", "On connect error called" + args + "" + args[0]);
//
////                Toast.makeText(getApplicationContext(), "Socket Disconnected", Toast.LENGTH_SHORT).show();
//
////                if (!AppConfig.getInstance().mSocket.io().reconnection())//TODO if false, logout
////                    AppConfig.getInstance().logoutUser();
//                AppConfig.getInstance().isHandShaked = false;
//                AppConfig.getInstance().isConnecting = false;
//
//                if (timerClockTick != null) {
//                    try {
//                        if (!isTaskRunning) {
//                            Log.d("SOCKETCONECION", "timer task called 2");
//                            timerClockTick.schedule(new TimerTask1(), 7000, 7000);
//                        }
//
//                    } catch (Exception e) {
//                        Log.d("SOCKETCONECION", "exception timer " + e.toString());
//                    }
//                } else {
//                }
//
////                    if (isFirstTimeTimer) {
////                        isFirstTimeTimer = false;
////
////
////                    }
//            }
//        });
//    }

    private void regSocketDisconnect() {

        AppConfig.getInstance().mSocket.off(EVENT_DISCONNECT);
        AppConfig.getInstance().mSocket.on(EVENT_DISCONNECT, new Emitter.Listener() {
            @Override
            public void call(Object... args) {

                AppConfig.getInstance().isConnecting = false;
                Log.d("SOCKETCONECION", "disconnect called");

                Handler handler = new Handler(Looper.getMainLooper());
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        manageSocketConnection();
                    }
                }, 2000);


            }
        });
    }


    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        //now getIntent() should always return the last received intent
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (AppConfig.getInstance() != null)//id some view  !=null => activity in initialized
            performActionAgainstFCM();
        manageSocketConnection();

        LocalBroadcastManager.getInstance(this).registerReceiver(mMessageReceiver,
                new IntentFilter("key_broadcast_badge"));
    }

    @Override
    protected void onStop() {
        super.onStop();
        AppConfig.getInstance().isAppRunnig = false;
    }

    public static File getFile(Context context, Uri uri) throws IOException {
        File destinationFilename = new File(context.getFilesDir().getPath() + File.separatorChar + queryName(context, uri));
        try (InputStream ins = context.getContentResolver().openInputStream(uri)) {
            createFileFromStream(ins, destinationFilename);
        } catch (Exception ex) {
            Log.e("Save File", ex.getMessage());
            ex.printStackTrace();
        }
        return destinationFilename;
    }

    public static void createFileFromStream(InputStream ins, File destination) {
        try (OutputStream os = new FileOutputStream(destination)) {
            byte[] buffer = new byte[4096];
            int length;
            while ((length = ins.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
            os.flush();
        } catch (Exception ex) {
            Log.e("Save File", ex.getMessage());
            ex.printStackTrace();
        }
    }

    private static String queryName(Context context, Uri uri) {
        Cursor returnCursor =
                context.getContentResolver().query(uri, null, null, null, null);
        assert returnCursor != null;
        int nameIndex = returnCursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
        returnCursor.moveToFirst();
        String name = returnCursor.getString(nameIndex);
        returnCursor.close();
        return name;
    }

    public static File getTempFile(Context context) {
        File imageFile = new File(context.getExternalCacheDir(), "image_");
//        imageFile.getParentFile().mkdirs();
        return imageFile;
    }

    public File getFile(Uri uri) {
        File file = null;
        try {
            InputStream stream = this.getContentResolver().openInputStream(uri);
            file = File.createTempFile("image_", ".jpeg", getCacheDir());
            org.apache.commons.io.FileUtils.copyInputStreamToFile(stream, file);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return file;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        File imageFile = getTempFile(this);
        if (resultCode == Activity.RESULT_OK) {
            //Image Uri will not be null for RESULT_OK

            Uri uri = data.getData();
            File file = getFile(uri);

            Fragment fragment = getSupportFragmentManager().findFragmentByTag(AppConstt.FragTag.FN_IntroViewPagerFragment);
            if (fragment != null && fragment instanceof IntroViewPagerFragment) {
                ((IntroViewPagerFragment) fragment).updateImage(uri, file);
            } else {
                Fragment fragmentVerify = getSupportFragmentManager().findFragmentByTag(AppConstt.FragTag.FN_UserProfileFragment);
                if (fragmentVerify != null && fragmentVerify instanceof UserProfileFragment) {
                    ((UserProfileFragment) fragmentVerify).updateImage(uri, file);
                } else {
                    Fragment fragmentChat = getSupportFragmentManager().findFragmentByTag(AppConstt.FragTag.FN_UserChatFragment);
                    if (fragmentChat != null && fragmentChat instanceof ChatFragment) {
                        ((ChatFragment) fragmentChat).updateImage(uri, file);
                    }else {
                        Fragment fragmentMore = getSupportFragmentManager().findFragmentByTag(AppConstt.FragTag.FN_MoreFragment);
                        if (fragmentMore != null && fragmentMore instanceof MoreFragment) {
                            ((MoreFragment) fragmentMore).updateImage(uri, file);
                        }
                    }
                }
            }

            // Use Uri object instead of File to avoid storage permissions
//                    imgProfile.setImageURI(uri)
        } else if (resultCode == ImagePicker.RESULT_ERROR) {
            Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Task Cancelled", Toast.LENGTH_SHORT).show();
        }
    }

    private void initData() {
        mFragMgr = getSupportFragmentManager();

        setToolbarState(AppConstt.ToolbarState.EMPTY);
        updateCartCounter();

        wasNavedToNotifications = false;
    }

    private void setToolbar() {
        rlToolbar = findViewById(R.id.act_main_rl_toolbar);
        llConvert = findViewById(R.id.laytlbr_ll_convert);

        llBack = findViewById(R.id.laytlbr_ll_back);
        llBack.setOnClickListener(this);
        llConvert.setOnClickListener(this);

        txvTitle = findViewById(R.id.laytlbr_txv_title);
        txvStatus = findViewById(R.id.laytlbr_txv_status);
        rlToolbar.setVisibility(View.GONE);
        setToolbarVisiblity(View.GONE);

    }

    private void setBottomTabBar() {

        colorBtabOn = ContextCompat.getColor(this, R.color.thm_yellow);
        colorBtabOff = ContextCompat.getColor(this, R.color.white);

        arrllBottomTab = new LinearLayout[NUM_BOTTOM_TABS];
        arrllBottomTab[BOTTO_TAB_HOME] = findViewById(R.id.laybttab_ll_home);
        arrllBottomTab[BOTTOM_TAB_CONNECT] = findViewById(R.id.laybttab_ll_connect);
        arrllBottomTab[BOTTOM_TAB_LIVEFEEDS] = findViewById(R.id.laybttab_ll_live_feeds);
        arrllBottomTab[BOTTOM_TAB_ACTIVITIES] = findViewById(R.id.laybttab_ll_activities);
        arrllBottomTab[BOTTOM_TAB_MORE] = findViewById(R.id.laybttab_ll_settings);
        for (int i = 0; i < NUM_BOTTOM_TABS; i++)
            arrllBottomTab[i].setOnClickListener(this);


        arrchbBottomTab = new CheckBox[NUM_BOTTOM_TABS];
        arrchbBottomTab[BOTTO_TAB_HOME] = findViewById(R.id.laybttab_chb_home);
        arrchbBottomTab[BOTTOM_TAB_CONNECT] = findViewById(R.id.laybttab_chb_connect);
        arrchbBottomTab[BOTTOM_TAB_LIVEFEEDS] = findViewById(R.id.laybttab_chb_live_feeds);
        arrchbBottomTab[BOTTOM_TAB_ACTIVITIES] = findViewById(R.id.laybttab_chb_activities);
        arrchbBottomTab[BOTTOM_TAB_MORE] = findViewById(R.id.laybttab_chb_settings);

        arrtxvBottomTab = new TextView[NUM_BOTTOM_TABS];
        arrtxvBottomTab[BOTTO_TAB_HOME] = findViewById(R.id.laybttab_txv_home);
        arrtxvBottomTab[BOTTOM_TAB_CONNECT] = findViewById(R.id.laybttab_txv_connect);
        arrtxvBottomTab[BOTTOM_TAB_LIVEFEEDS] = findViewById(R.id.laybttab_txv_live_feeds);
        arrtxvBottomTab[BOTTOM_TAB_ACTIVITIES] = findViewById(R.id.laybttab_txv_activities);
        arrtxvBottomTab[BOTTOM_TAB_MORE] = findViewById(R.id.laybttab_txv_setting);

        rlBottomTabContainer = findViewById(R.id.act_main_rl_bttabbar);
        vewBottomPlaceholder = findViewById(R.id.act_main_vew_bottomplaceholder);
        rlBadge = findViewById(R.id.laybttab_rl_badge);
//        rlAddNewLoan = findViewById(R.id.laybttab_ll_add_loan_btm);

//        rlAddNewLoan.setOnClickListener(this);

        setBottomTabVisiblity(View.VISIBLE);

    }


    private BroadcastReceiver mMessageReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            // Get extra data included in the Intent
            String message = intent.getStringExtra("message");
            rlBadge.setVisibility(View.VISIBLE);
        }
    };


    private void switchBottomTab(int tabNum) {
        for (int i = 0; i < NUM_BOTTOM_TABS; i++) {
            if (tabNum == -1) {
                arrchbBottomTab[i].setChecked(false);
                arrtxvBottomTab[i].setTextColor(getResources().getColor(R.color.red_light));
            } else {
//                arrchbBottomTab[i].setChecked(i == tabNum);

                if (i == tabNum) {
                    Log.d("LOG_CT", "switchBottomTab true: "+i);
                    arrchbBottomTab[i].setChecked(true);
                    arrtxvBottomTab[i].setTextColor(getResources().getColor(R.color.thm_red));
                } else {
                    Log.d("LOG_CT", "switchBottomTab false: "+i);
                    arrchbBottomTab[i].setChecked(false);
                    arrtxvBottomTab[i].setTextColor(getResources().getColor(R.color.red_light));
                }
                bottomTabState = i;
            }
        }
    }

    public void setFirstFragment() {
        navToHomeFragment();
    }

    private void performActionAgainstFCM() {
        try {
            Intent intent = getIntent();
            int tempOrderId = intent.getIntExtra(AppConstt.Notifications.PUSH_ORDER_ID,
                    AppConstt.Notifications.TYPE_NIL);
            switch (intent.getIntExtra(AppConstt.Notifications.PUSH_TYPE, AppConstt.Notifications.TYPE_NIL)) {

                case AppConstt.Notifications.TYPE_ADMIN_PUSH:
//                    navtoNotificationsFragment();
                    break;
                default:
                    break;
            }

            getIntent().removeExtra(AppConstt.Notifications.PUSH_TYPE);
            getIntent().removeExtra(AppConstt.Notifications.PUSH_ORDER_ID);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearMyBackStack() {
        int count = mFragMgr.getBackStackEntryCount();
        for (int i = 0; i < count; ++i) {
            mFragMgr.popBackStackImmediate();

        }
        setToolbarState(AppConstt.ToolbarState.EMPTY);
//        txvTitle.setText(getResources().getString(R.string.frg_hom_ttl));
    }

    public void clearMyBackStack(int baselevel) {
        int count = mFragMgr.getBackStackEntryCount();
        for (int i = baselevel; i < count; ++i) {
            mFragMgr.popBackStackImmediate();

        }
        setToolbarState(AppConstt.ToolbarState.EMPTY);
//        txvTitle.setText(getResources().getString(R.string.frg_hom_ttl));
    }


    //region Navigations
    public void navToHomeFragment() {
        switchBottomTab(BOTTO_TAB_HOME);
        clearMyBackStack();
        setBottomTabVisiblity(View.VISIBLE);
        setHeaderTitle(getString(R.string.ttl_prdmenu));
        setToolbarState(AppConstt.ToolbarState.EMPTY);
//
        Fragment frg = new HomeFragment();
        FragmentTransaction mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_HomeFragment);
        mFragTransctn.commit();
    }

    public void navToInterestFragment() {
//        switchBottomTab(BOTTOM_TAB_CONNECT);
        clearMyBackStack();
        setHeaderTitle(getString(R.string.ttl_prdmenu));
        setToolbarState(AppConstt.ToolbarState.EMPTY);
//
        Fragment frg = new InterestTagsFragment();
        FragmentTransaction mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_InterestFragment);
        mFragTransctn.commit();
    }

    public void navToIntroViewPagerFragment() {
//        switchBottomTab(BOTTOM_TAB_CONNECT);
        clearMyBackStack();
        setHeaderTitle(getString(R.string.ttl_prdmenu));
        setToolbarState(AppConstt.ToolbarState.EMPTY);
        setBottomTabVisiblity(View.GONE);
//
        Fragment frg = new IntroViewPagerFragment();
        FragmentTransaction mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_IntroViewPagerFragment);
        mFragTransctn.commit();
    }

    public void navToConnectFragment() {
        switchBottomTab(BOTTOM_TAB_ACTIVITIES);
        clearMyBackStack();
//        setHeaderTitle("Repay");
        setToolbarState(AppConstt.ToolbarState.EMPTY);

        Fragment frg = new ConnectFragment();
        mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_ConnectFragment);
        mFragTransctn.commit();
    }


    public void navToChatListFragment() {
        rlBadge.setVisibility(View.GONE);
        switchBottomTab(BOTTOM_TAB_CONNECT);
        clearMyBackStack();
//        setHeaderTitle("Repay");
        setToolbarState(AppConstt.ToolbarState.EMPTY);

        Fragment frg = new ChatListFragment();
        mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_ConnectFragment);
        mFragTransctn.commit();
    }

    public void navToNotificationsFragment() {
        switchBottomTab(BOTTOM_TAB_ACTIVITIES);
        clearMyBackStack();
        setHeaderTitle(getString(R.string.ttl_notifications));
        setToolbarState(AppConstt.ToolbarState.EMPTY);

        Fragment frg = new ActivityFragment();
        mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_ActivitiesFragment);
        mFragTransctn.commit();
    }

    public void navToLiveFeedFragment() {
        switchBottomTab(BOTTOM_TAB_LIVEFEEDS);
//        clearMyBackStack();
        setHeaderTitle("Loan Calculator");
        setToolbarState(AppConstt.ToolbarState.EMPTY);

        Fragment frg = new LiveFeedsFragment();
        mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_LiveFeedsFragment);
        mFragTransctn.commit();
    }

    public void navtoMoreFragment() {
        switchBottomTab(BOTTOM_TAB_MORE);
        clearMyBackStack();
        setHeaderTitle(getString(R.string.ttl_more));
        setToolbarState(AppConstt.ToolbarState.EMPTY);

        Fragment frg = new MoreFragment();
        mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.no_anim, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
        mFragTransctn.replace(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_MoreFragment);
        mFragTransctn.commit();
    }


    private void navtoCartFragment() {
//        switchBottomTab(BOTTOM_HOME_SECONDARY_ITEM);
//        clearMyBackStack(1);
//        clearMyBackStack();
//        setHeaderTitle(getString(R.string.ttl_cart));
//        setToolbarState(AppConstt.ToolbarState.DELETE);
//
//        Fragment frg = new CartFragment();
//        mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.enter_from_left, R.anim.exit_to_right,
//                R.anim.enter_from_right, R.anim.exit_to_left);
//        mFragTransctn.add(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_CartFragment);
//        mFragTransctn.addToBackStack(AppConstt.FragTag.FN_CartFragment);
//        mFragTransctn.commit();

//            clearMyBackStackPost(AppConstt.FN_CartFragment);
    }


    ///////////////////Level Two Navigations///////////////////

    private void navtoNotificationsFragment() {
        wasNavedToNotifications = true;

        switchBottomTab(BOTTOM_HOME_SECONDARY_ITEM);
        clearMyBackStack();
        setHeaderTitle(getString(R.string.ttl_notifications));
        setToolbarState(AppConstt.ToolbarState.EMPTY);
//
//        Fragment frg = new NotificationsFragment();
//        mFragTransctn = mFragMgr.beginTransaction();
//        mFragTransctn.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
//                R.anim.enter_from_left, R.anim.exit_to_right);
//        mFragTransctn.add(R.id.act_main_content_frg, frg, AppConstt.FragTag.FN_NotificationsFragment);
//        mFragTransctn.addToBackStack(AppConstt.FragTag.FN_NotificationsFragment);
//        mFragTransctn.commit();
    }

    //endregion

    @Override
    public void onClick(View v) {
        switch (v.getId()) {

            case R.id.laybttab_ll_home:
                navToHomeFragment();
                break;

            case R.id.laybttab_ll_connect:
                navToChatListFragment();
                break;

            case R.id.laybttab_ll_live_feeds:
                navToLiveFeedFragment();
                break;
            case R.id.laybttab_ll_activities:
               navToConnectFragment();
                break;

            case R.id.laybttab_ll_settings:
                navtoMoreFragment();
                break;
            case R.id.laytlbr_ll_back:
                onBackPressed();
                break;
            case R.id.laytlbr_ll_convert:
                break;
            default:
                break;
        }
    }

    @Override
    public void onBackPressed() {

        if (AppConfig.getInstance().shouldHomeCalled) {

            setFirstFragment();

        } else {
            if (mFragMgr.getBackStackEntryCount() > 0) {
                mFragMgr.popBackStack();

//                if (mFragMgr.getBackStackEntryCount() == 1) {
//                    switch (bottomTabState) {
//
//                        case BOTTOM_TAB_PRD_MENU:
//                            setHeaderTitle(getString(R.string.ttl_prdmenu));
//                            setToolbarState(AppConstt.ToolbarState.EMPTY);
//                            break;
//
//                        case BOTTOM_TAB_ORDERS:
//                            setHeaderTitle(getString(R.string.ttl_orders));
//                            setToolbarState(AppConstt.ToolbarState.EMPTY);
//                            break;
//
//                        case BOTTOM_TAB_OFFERS:
//                            setHeaderTitle(getString(R.string.ttl_offers));
//                            setToolbarState(AppConstt.ToolbarState.EMPTY);
//                            break;
//
//                        case BOTTOM_TAB_MORE:
//                            setHeaderTitle(getString(R.string.ttl_more));
//                            setToolbarState(AppConstt.ToolbarState.EMPTY);
//                            break;
//
//                        default:
//                            break;
//                    }
//
//                    setToolbarVisiblity(View.VISIBLE);
//                }
            } else {
//            super.onBackPressed();
                this.finish();
            }
        }


    }

    //region IBadgeUpdateListener

    @Override
    public void setBottomTabVisiblity(int mVisibility) {

        if (mVisibility == View.GONE) {
            rlBottomTabContainer.setVisibility(View.GONE);
            vewBottomPlaceholder.setVisibility(View.GONE);
        } else {
            rlBottomTabContainer.setVisibility(View.VISIBLE);
            vewBottomPlaceholder.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void setToolbarVisiblity(int mVisibility) {

        if (mVisibility == View.GONE) {
            rlToolbar.setVisibility(View.GONE);
        } else {
            rlToolbar.setVisibility(View.GONE);
        }
    }

    @Override
    public void setToolbarState(byte mState) {
        switch (mState) {

            case AppConstt.ToolbarState.EMPTY:
                llBack.setVisibility(View.GONE);
                rlToolbar.setVisibility(View.GONE);
                txvStatus.setVisibility(View.GONE);
                llConvert.setVisibility(View.GONE);
                break;

            case AppConstt.ToolbarState.BACK:
                llBack.setVisibility(View.VISIBLE);
                rlToolbar.setVisibility(View.GONE);
                txvStatus.setVisibility(View.GONE);
                llConvert.setVisibility(View.GONE);
                Log.d("LOG_CT", "setToolbarState: called");
                break;

            case AppConstt.ToolbarState.CANCEL:
                llBack.setVisibility(View.VISIBLE);
                rlToolbar.setVisibility(View.GONE);
                txvStatus.setVisibility(View.GONE);
                llConvert.setVisibility(View.GONE);
                break;

            case AppConstt.ToolbarState.DELETE:
                llBack.setVisibility(View.VISIBLE);
                rlToolbar.setVisibility(View.GONE);
                txvStatus.setVisibility(View.GONE);
                llConvert.setVisibility(View.GONE);
                break;
            case AppConstt.ToolbarState.VIEWLOAN:
                llBack.setVisibility(View.VISIBLE);
                rlToolbar.setVisibility(View.GONE);
                txvStatus.setVisibility(View.VISIBLE);
                llConvert.setVisibility(View.GONE);
                break;
            case AppConstt.ToolbarState.LOANCONVERT:
                llBack.setVisibility(View.GONE);
                rlToolbar.setVisibility(View.GONE);
                llConvert.setVisibility(View.VISIBLE);
                txvStatus.setVisibility(View.GONE);
                break;

            case AppConstt.ToolbarState.HIDDEN:
            default:
                rlToolbar.setVisibility(View.GONE);
                break;

        }
    }


    @Override
    public void switchStatusBarColor(boolean isDark) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
//                window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
//                window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            if (isDark)
                window.setStatusBarColor(Color.BLACK);
            else
                window.setStatusBarColor(ContextCompat.getColor(this, R.color.thm_light_green));
        }
    }

    @Override
    public boolean setHeaderTitle(String strAppTitle) {
        try {
            txvTitle.setText(strAppTitle);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateCartCounter() {
        try {
            txvCntrCart.setText(AppConfig.getInstance().numberToCurrLang("" +
                    0));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    //endregion

    //region Permissions
    public boolean isGrantedPermCamera() {
        if (Build.VERSION.SDK_INT >= 23) {
            int hasCameraPermission = checkSelfPermission(android.Manifest.permission.CAMERA);
            if (hasCameraPermission != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{android.Manifest.permission.CAMERA},
                        AppConstt.REQ_CODE_PERM_CAMERA);
                return false;
            }
            return true;
        } else
            return true;
    }

    public boolean isGrantedPermWriteExternalStorage() {
        if (Build.VERSION.SDK_INT >= 23) {
            int hasWritePermission = checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
            if (hasWritePermission != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        AppConstt.REQ_CODE_PERM_STORAGE);
                return false;
            }
            return true;
        } else
            return true;
    }
    //endregion

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        switch (requestCode) {
            case AppConstt.REQ_CODE_PERM_CAMERA:
                //was crashing here
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    if (isGrantedPermWriteExternalStorage()) {
//                        getCameraPic();
                    }

                } else {
//                    CustomToast.showToastMessage(this, AppConstt.MSG_ERROR.PERMISSION, Toast.LENGTH_SHORT);
                }
                break;
            case AppConstt.REQ_CODE_PERM_STORAGE:
                //was crashing here
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    if (isCameraIntentCalled) {
//                        getCameraPic();
//                    } else
//                        getGalleryPic();

                    // Permission Granted

                } else {
//                    CustomToast.showToastMessage(this, AppConstt.MSG_ERROR.PERMISSION, Toast.LENGTH_SHORT);
                }
                break;
            default:
                super.onRequestPermissionsResult(requestCode, permissions, grantResults);
                break;
        }
    }
}
