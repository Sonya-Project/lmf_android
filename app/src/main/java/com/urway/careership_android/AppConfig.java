package com.urway.careership_android;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;

import androidx.core.text.TextUtilsCompat;
import androidx.multidex.BuildConfig;

import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.Window;
import android.view.WindowManager;
import com.google.gson.Gson;
import com.urway.careership_android.ConnectAuxiliries.DModel_MentorForm;
import com.urway.careership_android.IntroAuxiliaries.DModelNewUser;
import com.urway.careership_android.IntroAuxiliaries.DModelUser;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.IWebCallback;
import com.urway.careership_android.Utils.IWebIndexedCallback;
import com.urway.careership_android.Utils.IWebPaginationCallback;
import com.urway.careership_android.Utils.RModel_Message;

import java.net.URISyntaxException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

import io.socket.client.IO;
import io.socket.client.Manager;
import io.socket.client.Socket;
import io.socket.emitter.Emitter;
import io.socket.engineio.client.Transport;
//import com.urway.careership_android.;
import io.socket.engineio.client.transports.WebSocket;

/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public class AppConfig {

    private static AppConfig ourInstance;// = new AppConfig(null);

    //General golbal data for the App
    private Context mContext;
    private SharedPreferences sharedPref;
    private SharedPreferences.Editor editor;
    public int scrnWidth, scrnHeight;

    //Custom Font Type Face
    public Typeface tfAppDefault;
    public DModelUser mUser;
    public DModelNewUser mTempNewUser;
    public DModel_MentorForm mTempMentorForm;



    public boolean isAppRunnig, isCommingFromSplash, isSwitchingLang, isEnglishMode, isComingFromForgotPassword,
            isComingFromGoogleSignIn, shouldHomeCalled, shouldReloadOnHidden, isSubscriptionScreenOpened;
    public int marginToast;
    public int nFCMCounter,singleNotificationId;
    public String urlWebview;
    public String currentAppVersion;

    public Socket mSocket;
    public boolean isSocketConnected, isSocketConfigured, isHandShaked, isConnecting;

    private AppConfig(Context _mContext) {
        if (_mContext != null) {

            this.mContext = _mContext;
            this.scrnWidth = 0;
            this.scrnHeight = 0;
            this.tfAppDefault = Typeface.DEFAULT;


            this.marginToast = (int) (TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 100
                    , mContext.getResources().getDisplayMetrics()));


            Random random = new Random();
            this.nFCMCounter = random.nextInt(9999 - 1000) + 1000;

            initUserSessionData();

            this.configureSocketIO();
        }
    }

    private void initUserSessionData() {

        this.isAppRunnig = false;
        this.isCommingFromSplash = false;
        this.isSwitchingLang = false;
        this.isComingFromForgotPassword = false;
        this.isComingFromGoogleSignIn = false;
        this.shouldHomeCalled = false;
        this.shouldReloadOnHidden = false;
        this.isSubscriptionScreenOpened = false;

        this.mSocket = null;
        this.isSocketConfigured = false;


        this.sharedPref = mContext.getSharedPreferences(AppConstt.PREF_FILE_NAME, Context.MODE_PRIVATE);
        this.editor = sharedPref.edit();


        this.isEnglishMode = loadIsEnglish();

        this.mUser = new DModelUser();
        this.mTempNewUser = new DModelNewUser();
        this.singleNotificationId = 100;
//        this.mCart = new DModelCart();

        loadUserProfile();
    }

    protected static void initInstance(Context _mContext) {
        if (ourInstance == null) {
            // Create the instance
            ourInstance = new AppConfig(_mContext);
        }
    }

    public static AppConfig getInstance() {
        return ourInstance;
    }

    //region Regulate user custom screen settings
    public Context regulateDisplayScale(final Context baseContext) {
        Context newContext;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {

            DisplayMetrics displayMetrics = baseContext.getResources().getDisplayMetrics();
            Configuration configuration = baseContext.getResources().getConfiguration();
            String deviceInfo = Build.MANUFACTURER;
            float scaledDensity = ((float) displayMetrics.densityDpi / (float) DisplayMetrics.DENSITY_DEFAULT);

            if (deviceInfo.equalsIgnoreCase(AppConstt.DeviceManufacturer.Samsung) ||
                    deviceInfo.equalsIgnoreCase(AppConstt.DeviceManufacturer.Huawei)) {

                //Logic based on Assets/phone_data.txt file
                if (scaledDensity < 2.5) {
                    configuration.densityDpi = 320;//DisplayMetrics.DENSITY_XHIGH
                } else if (scaledDensity < 3.5) {
                    configuration.densityDpi = 480;
                    if (scaledDensity > 2.9 && scaledDensity < 3.0) {
                        //HuaweiNexus_6P One & Only Special Case
                        configuration.densityDpi = 640;
                    }
                } else if (scaledDensity <= 4.5) {
                    configuration.densityDpi = 640;
                } else {
                    //Future devices (D.N.E as per Dec 2019)
                    configuration.densityDpi = 800;
                }
                newContext = baseContext;//baseContext.createConfigurationContext(configuration);

            } else {
                //Xiaomi and all other unknown devices
                if (displayMetrics.densityDpi != DisplayMetrics.DENSITY_DEVICE_STABLE) {
                    // Current density is different from Default Density. Override it
                    displayMetrics.densityDpi = DisplayMetrics.DENSITY_DEVICE_STABLE;
                    configuration.densityDpi = DisplayMetrics.DENSITY_DEVICE_STABLE;
                    newContext = baseContext;//baseContext.createConfigurationContext(configuration);
                } else {
                    // Same density. Just use same context
                    newContext = baseContext;
                }
            }
        } else {
            // Old API. Screen zoom not supported
            newContext = baseContext;
        }

        return newContext;
    }

    public Context regulateDisplayScaleObselete(final Context baseContext) {
        Context newContext;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            DisplayMetrics displayMetrics = baseContext.getResources().getDisplayMetrics();
            Configuration configuration = baseContext.getResources().getConfiguration();
            if (displayMetrics.densityDpi != DisplayMetrics.DENSITY_DEVICE_STABLE) {
                // Current density is different from Default Density. Override it
                displayMetrics.densityDpi = DisplayMetrics.DENSITY_DEVICE_STABLE;
                configuration.densityDpi = DisplayMetrics.DENSITY_DEVICE_STABLE;
                newContext = baseContext;//baseContext.createConfigurationContext(configuration);
            } else {
                // Same density. Just use same context
                newContext = baseContext;
            }
        } else {
            // Old API. Screen zoom not supported
            newContext = baseContext;
        }
        return newContext;
    }

    public void regulateFontScale(final Configuration configuration, final Context baseContext) {
        //The maximum scale/size of font allowed in this app, if user has changed that from his/her phone settings
        final float MAX_FONTSCALE = 1.0f;
        if (configuration.fontScale != MAX_FONTSCALE) {
            configuration.fontScale = (float) MAX_FONTSCALE;
            DisplayMetrics metrics = baseContext.getResources().getDisplayMetrics();
            WindowManager wm = (WindowManager) baseContext.getSystemService(Context.WINDOW_SERVICE);
            wm.getDefaultDisplay().getMetrics(metrics);
            metrics.scaledDensity = configuration.fontScale * metrics.density;
//            Log.d("regulateDisplayScale", "fontScale: " + configuration.fontScale);
//            Log.d("regulateDisplayScale", "density: " + metrics.density);
//            Log.d("regulateDisplayScale", "scaledDensity: " + metrics.scaledDensity);
            baseContext.getResources().updateConfiguration(configuration, metrics);
        }
    }

    public void regulateFontScaleObselete(final Configuration configuration, final Context baseContext) {
        //The maximum scale/size of font allowed in this app, if user has changed that from his/her phone settings
        final float MAX_FONTSCALE = 1.0f;
        if (configuration.fontScale != MAX_FONTSCALE) {
            configuration.fontScale = (float) MAX_FONTSCALE;
            DisplayMetrics metrics = baseContext.getResources().getDisplayMetrics();
            WindowManager wm = (WindowManager) baseContext.getSystemService(Context.WINDOW_SERVICE);
            wm.getDefaultDisplay().getMetrics(metrics);
            metrics.scaledDensity = configuration.fontScale * metrics.density;
            baseContext.getResources().updateConfiguration(configuration, metrics);
        }
    }

    public void performLangCheck(Window _window) {
        if (_window != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
            _window.getDecorView().setLayoutDirection(TextUtilsCompat
                    .getLayoutDirectionFromLocale(Locale.getDefault()));
    }
    //endregion

    //region SocketIO
    private void configureSocketIO() {

        mSocket = null;

        IO.Options opts = new IO.Options();
        opts.forceNew = true;
        opts.reconnection = true;
        opts.reconnectionDelay = AppConstt.SocketIO.RECONNECTION_DELAY;
        opts.reconnectionAttempts = AppConstt.SocketIO.RECONNECTION_FREQUENCY;
//        opts.query = "token=" + mUser.AccToken;

//        logLengthyToken(mUser.getAuthToken());//TODO remove


        if (mUser.Authorization.length() > 0)
            isSocketConfigured = true;

        try {
            //mSocket = IO.socket(AppConstt.ServerUrl.DEB_URL_SOCKET, opts);
            mSocket = IO.socket(getBaseUrlSocket(), opts);


        } catch (URISyntaxException e) {
            e.printStackTrace();
            isSocketConfigured = false;
        }
    }

    private void logLengthyToken(String grandString) {
        if (grandString.length() > 4000) {
            int chunkCount = grandString.length() / 4000;
            for (int i = 0; i <= chunkCount; i++) {
                int max = 4000 * (i + 1);
                if (max >= grandString.length()) {
                    Log.d("LOG_AuthToken", "part " + i + " of " + chunkCount + ":" + grandString.substring(4000 * i));
                } else {
                    Log.d("LOG_AuthToken", "part " + i + " of " + chunkCount + ":" + grandString.substring(4000 * i, max));
                }
            }
        } else {
            Log.d("LOG_AuthToken", grandString);
        }
    }

    public void configureSocketIOWeakRequest() {
        if (!isSocketConfigured)
            configureSocketIO();
    }

    public void connectSocket(boolean isHandShaked) {
        if (!isHandShaked) {

            mSocket.io().on(Manager.EVENT_TRANSPORT, new Emitter.Listener() {
                @Override
                public void call(Object... args) {
                    Transport transport = (Transport) args[0];
                    transport.on(Transport.EVENT_REQUEST_HEADERS, new Emitter.Listener() {
                        @Override
                        public void call(Object... args) {
                            @SuppressWarnings("unchecked")
                            Map<String, List<String>> headers = (Map<String, List<String>>) args[0];
                            headers.put("cookie", Arrays.asList(""));
                        }
                    });
                }
            });
        }

        mSocket.connect();
    }

    public void disconnectSocket() {
        if (mSocket != null) {
            mSocket.close();
            mSocket.disconnect();
        }
    }

    public boolean isSocketConnected() {
        if (mSocket != null)
            return mSocket.connected();
        else
            return false;
    }
    //endregion

    //region Units conversions
    public String numberToCurrLang(String strNumber) {
        StringBuilder builder = new StringBuilder();

        if (isEnglishMode) {
            builder.append(strNumber);
        } else {
            char[] arabicChars = {'٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩'};
//        char[] arabicChars = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
            for (int i = 0; i < strNumber.length(); i++) {
                if (Character.isDigit(strNumber.charAt(i))) {
                    builder.append(arabicChars[(int) (strNumber.charAt(i)) - 48]);
                } else {
                    builder.append(strNumber.charAt(i));
                }
            }
        }

        return builder.toString();
    }

    public String priceToCurrLang(double _price, boolean isUnitRequired) {
        StringBuilder builder = new StringBuilder();
        if (isEnglishMode) {
            builder.append((AppConstt.UNIT_CURRENCY_EN + " "));
        } else {
            builder.append((AppConstt.UNIT_CURRENCY_AR + " "));
        }

//        builder.append(numberToCurrLang(String.format("%.2f", _price)));//Not working for arabic etc where , is being used
        NumberFormat formatter = NumberFormat.getNumberInstance();
        formatter.setMinimumFractionDigits(0);
        formatter.setMaximumFractionDigits(2);
        builder.append(numberToCurrLang("" + formatter.format(_price)));
//        builder.append(numberToCurrLang("" +
//                new BigDecimal(_price).setScale(2, RoundingMode.HALF_UP).doubleValue()));

        return builder.toString();
    }

    public String distanceToCurrLang(double _distance) {
        StringBuilder builder = new StringBuilder();


//        builder.append(numberToCurrLang(String.format("%.2f", _price)));//Not working for arabic etc where , is being used
        NumberFormat formatter = NumberFormat.getNumberInstance();
        formatter.setMinimumFractionDigits(0);
        formatter.setMaximumFractionDigits(1);
        builder.append(numberToCurrLang("" + formatter.format(_distance)));
//        builder.append(numberToCurrLang("" +
//                new BigDecimal(_distance).setScale(2, RoundingMode.HALF_UP).doubleValue()));

        if (isEnglishMode) {
            builder.append((" " + AppConstt.UNIT_DISTANCE_EN));
        } else {
            builder.append((" " + AppConstt.UNIT_DISTANCE_AR));
        }
        return builder.toString();
    }

    public String durationToCurrLang(double _distance) {
        StringBuilder builder = new StringBuilder();


//        builder.append(numberToCurrLang(String.format("%.2f", _price)));//Not working for arabic etc where , is being used
        NumberFormat formatter = NumberFormat.getNumberInstance();
        formatter.setMinimumFractionDigits(0);
        formatter.setMaximumFractionDigits(1);
        builder.append(numberToCurrLang("" + formatter.format(_distance)));
//        builder.append(numberToCurrLang("" +
//                new BigDecimal(_distance).setScale(2, RoundingMode.HALF_UP).doubleValue()));

        if (isEnglishMode) {
            builder.append((" " + AppConstt.UNIT_DURATION_EN));
        } else {
            builder.append((" " + AppConstt.UNIT_DURATION_AR));
        }
        return builder.toString();
    }
    //endregion

    //region Profile
    public void loadUserProfile() {
        mUser.User_Id = sharedPref.getInt("key_user_id", 0);
        mUser.FirstName = sharedPref.getString("key_user_fname", "");
        mUser.MiddleName = sharedPref.getString("key_user_mname", "");
        mUser.LastName = sharedPref.getString("key_user_lname", "");
        mUser.FullName = sharedPref.getString("key_user_name", "");
        mUser.Email = sharedPref.getString("key_user_email", "");
        mUser.interestTags = sharedPref.getString("key_user_tags", "");
        mUser.Phone = sharedPref.getString("key_user_phone", "");
        mUser.Image = sharedPref.getString("key_user_image", "");
        mUser.Address = sharedPref.getString("key_user_address", "");
        mUser.DOB = sharedPref.getString("key_user_dob", "");
        mUser.bankId = sharedPref.getString("key_user_bankid", "");
        mUser.bankDetails = sharedPref.getString("key_user_bankdetails", "");
        mUser.Type = sharedPref.getInt("key_user_type", AppConstt.UserType.DRIVER);
        mUser.isPushOn = sharedPref.getBoolean("key_user_ispush", true);
        mUser.isLoggedIn = sharedPref.getBoolean("key_user_isloggedin", false);
//        mUser.isLoggedIn = false;
        mUser.Authorization = sharedPref.getString("key_user_auth", "");
        mUser.isAdmin = sharedPref.getString("key_is_admin", "");
    }

    public void saveUserProfile() {
//        try {
//            byte ptext2[] = mUser.Authorization.getBytes();
//            mUser.Authorization = new String(ptext2, "UTF-8");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        editor.putInt("key_user_id", mUser.User_Id);
        editor.putString("key_user_fname", mUser.FirstName);
        editor.putString("key_user_mname", mUser.MiddleName);
        editor.putString("key_user_lname", mUser.LastName);
        editor.putString("key_user_name", mUser.FullName);
        editor.putString("key_user_email", mUser.Email);
        editor.putString("key_user_tags", mUser.interestTags);
        editor.putString("key_user_phone", mUser.Phone);
        editor.putString("key_user_image", mUser.Image);
        editor.putString("key_user_dob", mUser.DOB);
        editor.putString("key_user_address", mUser.Address);
        editor.putString("key_user_bankid", mUser.bankId);
        editor.putString("key_user_bankdetails", mUser.bankDetails);
        editor.putBoolean("key_user_isloggedin", mUser.isLoggedIn);
        editor.putString("key_user_auth", mUser.Authorization);
        editor.putString("key_is_admin", mUser.isAdmin);

        editor.commit();

        loadUserProfile();
    }

    public void deleteUserData() {
        //retain FCM token only
        String tmpToken = loadFCMDeviceToken();
        //retain Language as well
        boolean isEngChoosedTemp = loadIsEnglish();

        editor.clear();
        editor.commit();

        initUserSessionData();

        if (mContext != null) {
            // Clear all notifications
            NotificationManager notificationManager = (NotificationManager) mContext.getSystemService(Context.NOTIFICATION_SERVICE);
            notificationManager.cancelAll();
        }

        saveFCMDeviceToken(tmpToken);
        saveIsEnglish(isEngChoosedTemp);
    }
    //endregion

    public void navtoLogin() {

//        if (mUser.isLoggedIn) {
        deleteUserData();

        try {
            Intent intent = new Intent(MyApplication.mContext,
                    IntroActivity.class);

            // set the new task and clear flags
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            MyApplication.mContext.startActivity(intent);

        } catch (Exception e) {
            e.printStackTrace();
        }
//        }

    }

    //region Base URLs
    public String getBaseUrlApi() {
        if (!BuildConfig.DEBUG)
            return AppConstt.ServerUrl.REL_URL_API;
        else
            return AppConstt.ServerUrl.DEB_URL_API;
    }

    public String getBaseUrlPayStack() {
        if (!BuildConfig.DEBUG)
            return AppConstt.ServerUrl.REL_URL_PAYSTACK;
        else
            return AppConstt.ServerUrl.DEB_URL_PAYSTACK;
    }

    public String getBaseUrlImage() {
        if (!BuildConfig.DEBUG)
            return AppConstt.ServerUrl.REL_URL_IMG;
        else
            return AppConstt.ServerUrl.DEB_URL_IMG;
    }

    public String getBaseUrlThumbs() {
        if (!BuildConfig.DEBUG)
            return AppConstt.ServerUrl.REL_URL_THUMBS;
        else
            return AppConstt.ServerUrl.DEB_URL_THUMBS;
    }

    public String getBaseUrlSocket() {
        if (!BuildConfig.DEBUG)
            return AppConstt.ServerUrl.REL_URL_SOCKET;
        else
            return AppConstt.ServerUrl.DEB_URL_SOCKET;
    }
    //endregion

    //region Language Settings
    public void saveIsEnglish(boolean _isEnglishMode) {
        isEnglishMode = _isEnglishMode;
        editor.putBoolean("key_is_eng", _isEnglishMode);
        editor.commit();
    }

    public boolean loadIsEnglish() {
        isEnglishMode = sharedPref.getBoolean("key_is_eng", true);
        return isEnglishMode;
    }

    public boolean loadIsLangChoosed() {
        return sharedPref.getBoolean("key_is_choosed", false);
    }

    public void saveIsLangChoosed(boolean _isChoosed) {
        editor.putBoolean("key_is_choosed", _isChoosed);
        editor.commit();
    }

    public String getCurrentLang() {
        if (!isEnglishMode)
            return AppConstt.AppLang.LANG_AR;
        else
            return AppConstt.AppLang.LANG_EN;
    }

    public String getNetworkErrorMessage() {
        if (!isEnglishMode)
            return AppConstt.NetworkMsg.ERROR_NETWORK_AR;
        else
            return AppConstt.NetworkMsg.ERROR_NETWORK_EN;
    }

    public String getNetworkExceptionMessage(String _msg) {
        if (!BuildConfig.DEBUG) {
            if (!isEnglishMode)
                return AppConstt.NetworkMsg.EXCEPTION_NETWORK_AR;
            else
                return AppConstt.NetworkMsg.EXCEPTION_NETWORK_EN;
        } else {
            return _msg;
        }
    }
    //endregion

    //region Notifications Archieving
    public void saveNotifications(String strJsonOrders, String _lang) {
        editor.putString("key_Notifications" + "_" + _lang, strJsonOrders);
        editor.commit();
    }

    public String loadNotifications(String _lang) {
        return sharedPref.getString("key_Notifications" + "_" + _lang, null);
    }
    //endregion

    //region FCM Token Archieving
    public void saveFCMDeviceToken(String _token) {
        editor.putString("key_fcm_token", _token);
        editor.commit();
    }

    public String loadFCMDeviceToken() {
        return sharedPref.getString("key_fcm_token", "");
    }
    //endregion

    public boolean loadIsRevised() {
        return sharedPref.getBoolean("key_is_revised_v1", false);
    }

    public void saveIsRevised(boolean _isRevised) {
        editor.putBoolean("key_is_revised_v1", _isRevised);
        editor.commit();
    }

    //region Parsing Web Error Messages
    public void parsErrorMessage(final IWebCallback iWebCallback, byte[] responseBody) {
        try {
            Gson gson = new Gson();
            String strResponse = new String(responseBody, "UTF-8");
            RModel_Message responseObjectLocal = gson.fromJson(strResponse, RModel_Message.class);
            iWebCallback.onWebResult(false, responseObjectLocal.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            iWebCallback.onWebException(ex);
        }
    }

    public void parsErrorMessage(final IWebIndexedCallback iWebIndexedCallback, byte[] responseBody, int _index) {
        try {
            Gson gson = new Gson();
            String strResponse = new String(responseBody, "UTF-8");
            RModel_Message responseObjectLocal = gson.fromJson(strResponse, RModel_Message.class);
            iWebIndexedCallback.onWebResult(false, responseObjectLocal.getMessage(), _index);
        } catch (Exception ex) {
            ex.printStackTrace();
            iWebIndexedCallback.onWebException(ex, _index);
        }
    }

    public void parsErrorMessage(final IWebPaginationCallback iWebPaginationCallback, byte[] responseBody,
                                 final int _index, final int _currIndex) {
        try {
            Gson gson = new Gson();
            String strResponse = new String(responseBody, "UTF-8");
            RModel_Message responseObjectLocal = gson.fromJson(strResponse, RModel_Message.class);
            if (_index == _currIndex)
                iWebPaginationCallback.onWebInitialResult(false, responseObjectLocal.getMessage());
            else
                iWebPaginationCallback.onWebSuccessiveResult(false, false, responseObjectLocal.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            if (_index == _currIndex)
                iWebPaginationCallback.onWebInitialException(ex);
            else
                iWebPaginationCallback.onWebSuccessiveException(ex);
        }
    }
    //endregion

}
