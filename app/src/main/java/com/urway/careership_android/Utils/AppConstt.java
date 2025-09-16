package com.urway.careership_android.Utils;

import android.os.Environment;

import java.io.File;

public interface AppConstt {

    interface ServerUrl {

        //DEBUG urls
        String DEB_BASE_URL = "http://api-staging.lmfnetwork.com/";
        String DEB_URL_API = DEB_BASE_URL + "api/";
        String DEB_BASE_URL_CHAT = DEB_BASE_URL + "/chat";
        String DEB_URL_IMG = "https://lmf-bucket.s3.eu-west-2.amazonaws.com/uploads/";
        String DEB_URL_THUMBS = DEB_BASE_URL + "thumbs/";
        String DEB_URL_SOCKET = "ws://api-staging.lmfnetwork.com";
        String DEB_URL_PAYSTACK = "https://api.paystack.co/";


        //release server
        String REL_BASE_URL = "http://api-staging.lmfnetwork.com/";//TODO also add staging+live FCM files+ Googlemaps(debug+release) to this project
        String REL_URL_API = REL_BASE_URL + "api/";
        String REL_BASE_URL_CHAT = REL_BASE_URL + "/chat";
        String REL_URL_IMG = "https://lmf-bucket.s3.eu-west-2.amazonaws.com/uploads/";
        String REL_URL_THUMBS = REL_BASE_URL + "thumbs/";
        String REL_URL_SOCKET = "ws://api-staging.lmfnetwork.com";
        String REL_URL_PAYSTACK = "https://api.paystack.co/";


        String DIRECTION_URL = "https://maps.googleapis.com/maps/api/directions/json";
    }


    class LocUpdate {
        public static final long MIN_TIME_BW_UPDATES = 1000 * 5;
        public static final float MIN_DISTANCE_BW_UPDATES = 5;
    }
    String DATE_PATTERN_SOCKET1 = "EEEE MMM dd yyyy HH:mm:ss";

    interface ServerStatus {
        //Successes
        short OK = 200;
        short CREATED = 201;//
        short ACCEPTED = 202;//
        short NO_CONTENT = 204;//
        short RESET_CONTENT = 205;//

        //Failures
        short BAD_REQUEST = 400;//
        short UNAUTHORIZED = 401;
        short FORBIDDEN = 403;
        short DATABASE_NOT_FOUND = 404;//Items not found in db / Empty list
        short METHOD_NOT_ALLLOWED = 405;
        short NOT_ACCEPTABLE = 406;
        short CONFLICT = 409;//token expired
        short WRONG_ENTRY = 422;
        short INTERNAL_SERVER_ERROR = 500;
        short BAD_GATEWAY = 502;
        short HTTP_VERSION_NOTSUPPORTED = 505;
        short NETWORK_ERROR = 0;

        String GOOGLE_OK = "OK";
    }


    interface MobileMoneyStatus {
        public String SUCCESS = "success";
        public String PENDING = "pending";
        public String SEND_OTP = "send_otp";
        public String PAY_OFFLINE = "pay_offline";
        public String FAILED = "failed";
    }

    //validateRequestPermissionsRequestCode requires requestCode to be of 8 bits, i.e. range: 0-255.
    int REQ_CODE_PERM_STORAGE = 220;
    int REQ_CODE_PERM_CAMERA = 221;
    int REQ_CODE_PERM_CAMERA_STORAGE = 222;
    int REQ_CODE_PERM_LOCATION = 223;
    int REQ_CODE_SETTINGS_SCREEN = 224;

//        String IMAGE_DIR_PATH = Environment.getExternalStorageDirectory().toString() + "/CapTallAssets" + File.separator;
    String IMAGE_DIR_PATH = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS) + "/CapTallAssets" + File.separator;
    String PRIVATE_IMAGE_DIR = "myCategories";

    double MAX_PIC_SIZE_MB = (1024 * 1024) * 1.0;//1.5MB
    //Will be best at 1000*750
    int MAX_PIC_HEIGHT = 800;//Portrait case
    int MAX_PIC_WIDTH = 800;//Portrait case

    int GALLERY_INTENT_CALLED = 50;
    int GALLERY_KITKAT_INTENT_CALLED = 51;
    int CAMERA_INTENT_CALLED = 52;//;1337

    interface MSG_ERROR {
        String PERMISSION = "Permission Denied";
    }

    int VOID_LATLONG = 181;//as this is never possible on earth, so using as default value

    int PAGINATION_START_INDEX = 1;

    //Default Api Retry and Timeout in millis
    int LIMIT_API_RETRY = 1;
    int LIMIT_TIMOUT_MILLIS = 60000;

    String PREF_FILE_NAME = "pref_base_proj";
    String PREF_EXTRA_LANGSWITHCED = "lang_switched";


    //Notification States
    int STATE_NTF_OFF = 0;
    int STATE_NTF_ON = 1;


    //Currency Symbol
    String UNIT_CURRENCY_EN = "SAR ";
    String UNIT_CURRENCY_AR = "ريال";

    //Distance Symbol
    String UNIT_DISTANCE_EN = " KM";
    String UNIT_DISTANCE_AR = "كم ";

    //Duration Symbol
    String UNIT_DURATION_EN = " hrs";
    String UNIT_DURATION_AR = "hrs ";

    //Various quantities
    byte NUM_INTERESTS = 6;


    //Various limits
    int LIMIT_QNTTY_FLOOR = 0;
    int LIMIT_QNTTY_CIELING = 99;
    int LIMIT_DIGIT_CONTACT = 1;//TODO keep it 10
    int LIMIT_DIGIT_PASSWORD = 6;
    int LIMIT_PAGINATION_ERROR = 0;//Number of times the error message shown if pagination couldn't fetch more results

    //General Strings
    String EMAIL_PATTERN = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
    //    String PAK_MOBILE_PATTERN = "^((\+92)|(0092))-{0,1}\d{3}-{0,1}\d{7}$|^\d{11}$|^\d{4}-\d{7}\$";
    String PHONE_SEPARATOR = "-";
    String DATE_PATTERN = "yyyy-MM-dd HH:mm:ss";//2018-03-28 17:36:06
    String DATE_TIMEZONE = "UTC";


    interface AppLang {
        String LANG_EN = "en";
        String LANG_AR = "ar";
    }

    interface DeviceManufacturer {
        String Samsung = "samsung";
        String Huawei = "HUAWEI";
        String Xiaomi = "Xiaomi";
    }

    interface UserType {
        int CUSTOMER = 1;
        int DRIVER = 2;
    }

    interface DOCUMENT_IMAGES {
        String ID_FRONT = "id_front";
        String ID_BACK = "id_back";
        String PASSPORT = "passport";
        String UTILITY_BILL = "utility_bill";
        String BANK_STATEMENT = "banl_statement";
        String SOCIAL_NUM = "social_num";
        String REGISTERED_MOBILE = "registered_mobile_money";
        String NEW_PROPERTY_CONTRACT = "new_property_contract";
    }

    interface FragTag {
        //Fragment Tags
        String FN_SplashFragment = "SplashFragment";
        String FN_WelcomeFragment = "WelcomeFragment";
        String FN_SignInFragment = "SignInFragment";
        String FN_SignUpFragment = "SignUpFragment";
        String FN_StartQuizFragment = "StartQuizFragment";
        String FN_ViewQuizFragment = "ViewQuizFragment";
        String FN_MentorSignupOneFragment = "MentorSignupOneFragmen";
        String FN_MentorSignupTwoFragment = "MentorSignupTwoFragmen";
        String FN_MentorSignupThreeFragment = "MentorSignupThreeFragmen";
        String FN_MentorSignupFourFragment = "MentorSignupFourFragmen";
        String FN_AboutFragment = "AboutFragmen";
        String FN_MentorProfileFragment = "MentorProfileFragmen";
        String FN_EventDetailFragment = "EventDetailsFragment";
        String FN_SignUpEmailFragment = "SignUpEmailFragment";
        String FN_SignUpPasswordFragment = "SignUpPasswordFragment";
        String FN_IntroViewPagerFragment = "IntroViewPagerFragment";
        String FN_ForgotPasswordFragment = "ForgotPasswordFragment";
        String FN_CourseDetailFragment = "CourseDetailFragment";
        String FN_UserProfileFragment = "UserProfileFragment";
        String FN_UserChatFragment = "UserChatFragment";
        String FN_EditProfileFragment = "EditProfileFragment";
        String FN_CategoriesFragment = "CategoriesFragment";
        String FN_RecentlyJoinedFragment = "RecentlyJoinedFragment";
        String FN_AllCoursesFragment = "AllCoursesFragment";
        String FN_BlogDetailFragment = "BlogDetailFragment";
        String FN_AllEventsFragment = "AllEventsFragment";
        String FN_AllPodcastFragment = "AllPodcastFragment";
        String FN_VerificationFragment = "VerificationFragment";
        String FN_ChangePasswordFragment = "ChangePasswordFragment";
        String FN_SubscriptionPlansFragment = "SubscriptionPlansFragment";
        String FN_CheckEligibilityFragment = "CheckEligibilityFragment";
        String FN_DocumentVerificationFragment = "DocumentVerificationFragment";
        String FN_CustomerValidation1Fragment = "CustomerValidation1Fragment";
        String FN_CustomerValidation2Fragment = "CustomerValidation2Fragment";
        String FN_PersonalLoanValidationFragment = "PersonalLoanValidationFragment";
        String FN_IncomeVerificationFragment = "IncomeVerificationFragment";
        String FN_ColletralValuationFragment = "ColletralValuationFragment";
        String FN_HomeAndMortgageFragment = "HomeAndMortgageFragment";
        String FN_MortgageFragment = "MortgageFragment";
        String FN_LoanDetailFragment = "LoanDetailFragment";
        String FN_InstallementDetailFragment = "InstallementDetailFragment";
        String FN_BankDetailsListFragment = "BankDetailsListFragment";
        String FN_ContactUsFragment = "ContactUsFragment";
        String FN_FavouritFragment = "FavouritFragment";
        String FN_CommunityFragment= "CommunityFragment";
        String FN_AddBankDetailFragment = "AddBankDetailFragment";
        String FN_PaymentMethodFragment = "PaymentMethodFragment";
        String FN_PaymentDetailsFragment = "PaymentDetailsFragment";
        String FN_AddCardDetailsFragment = "AddCardDetailsFragment";
        String FN_InvoiceDetailFragment = "InvoiceDetailFragment";

        //Main
        String FN_ProdMenuFragment = "ProdMenuFragment";
        String FN_HomeFragment = "HomeFragment";
        String FN_InterestFragment = "InterestFragment";
        String FN_VideoDetailFragment = "VideoDetailFragment";
        String FN_PodcastDetailFragment = "PodcastDetailFragment";
        String FN_OrdersFragment = "OrdersFragment";
        String FN_ConnectFragment = "ConnectFragment";
        String FN_LiveFeedsFragment = "LiveFeedsFragment";
        String FN_OffersFragment = "OffersFragmen";
        String FN_MoreFragment = "MoreFragment";
        String FN_CartFragment = "CartFragment";
        String FN_LoanCalculatorFragment = "LoanCalculatorFragment";

        String FN_ProfileFragment = "ProfileFragment";
        String FN_NotificationsFragment = "NotificationsFragment";
        String FN_TransacationHistoryFragment = "TransacationHistoryFragment";
        String FN_WebPageFragment = "WebPageFragment";
        String FN_ActivitiesFragment = "ActivitiesFragment";
    }

    interface SocketIO {
        //        String mUserToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyIkX18iOnsic3RyaWN0TW9kZSI6dHJ1ZSwic2VsZWN0ZWQiOnt9LCJnZXR0ZXJzIjp7fSwiX2lkIjoiNWE1ODVjOGJkM2NiOGQ0NzRlYzczOWIyIiwid2FzUG9wdWxhdGVkIjpmYWxzZSwiYWN0aXZlUGF0aHMiOnsicGF0aHMiOnsibW9iaWxlIjoiaW5pdCIsIm5hbWUiOiJpbml0IiwidXNlclR5cGUiOiJpbml0IiwiYWNjZXNzTGV2ZWwiOiJpbml0IiwiX192IjoiaW5pdCIsInBhc3N3b3JkIjoiaW5pdCIsImVtYWlsIjoiaW5pdCIsImNpdHkiOiJpbml0IiwiZ2VuZGVyIjoiaW5pdCIsImNyZWF0ZWRBdCI6ImluaXQiLCJ1cGRhdGVkQXQiOiJpbml0IiwiX2lkIjoiaW5pdCJ9LCJzdGF0ZXMiOnsiaWdub3JlIjp7fSwiZGVmYXVsdCI6e30sImluaXQiOnsiX192Ijp0cnVlLCJhY2Nlc3NMZXZlbCI6dHJ1ZSwicGFzc3dvcmQiOnRydWUsImVtYWlsIjp0cnVlLCJtb2JpbGUiOnRydWUsImNpdHkiOnRydWUsIm5hbWUiOnRydWUsImdlbmRlciI6dHJ1ZSwidXNlclR5cGUiOnRydWUsImNyZWF0ZWRBdCI6dHJ1ZSwidXBkYXRlZEF0Ijp0cnVlLCJfaWQiOnRydWV9LCJtb2RpZnkiOnt9LCJyZXF1aXJlIjp7fX0sInN0YXRlTmFtZXMiOlsicmVxdWlyZSIsIm1vZGlmeSIsImluaXQiLCJkZWZhdWx0IiwiaWdub3JlIl19LCJwYXRoc1RvU2NvcGVzIjp7fSwiZW1pdHRlciI6eyJkb21haW4iOm51bGwsIl9ldmVudHMiOnt9LCJfZXZlbnRzQ291bnQiOjAsIl9tYXhMaXN0ZW5lcnMiOjB9LCIkb3B0aW9ucyI6dHJ1ZX0sImlzTmV3IjpmYWxzZSwiX2RvYyI6eyJhY2Nlc3NMZXZlbCI6Im5vbmUiLCJkZXZpY2VJbmZvIjp7fSwiX192IjowLCJwYXNzd29yZCI6IiQyYSQxMCRHeTJzeEx3LkdKekx4SkZ5OC40ZEFlT3dxN2VtODdlWmJ5Nm1XU3UyYnBvMk9LSXlQbUR3cSIsImVtYWlsIjoiYWJyYXJAZ21haWwuY29tIiwibW9iaWxlIjoiOTIzNDU1NjExODA4IiwiY2l0eSI6IlJpeWFkaCIsIm5hbWUiOiJBYnJhciBBaG1lZCIsImdlbmRlciI6Im1hbGUiLCJ1c2VyVHlwZSI6ImRyaXZlciIsImNyZWF0ZWRBdCI6IjIwMTgtMDEtMTJUMDY6NTg6MTkuNDg1WiIsInVwZGF0ZWRBdCI6IjIwMTgtMDEtMTJUMDY6NTg6MTkuNDg1WiIsIl9pZCI6IjVhNTg1YzhiZDNjYjhkNDc0ZWM3MzliMiJ9LCIkaW5pdCI6dHJ1ZSwiaWF0IjoxNTE1NzQwMzE2LCJleHAiOjE1MTgxNTk1MTZ9.9wwfjouuo2ZM1_nobBBZ8lFoJ_U4_skmqpIZWi1JxrU";
//        String mUserId = "5a585c8bd3cb8d474ec739b2";
        //        String BASE_URL_CHAT = "http://40.83.125.80:1337/";
//        String SOCKET_HEADER = "apiKey=andpercent&apiSecret=andpercent";


        String LBCT_INTENT_PONG = "LBCT_INTENT_PONG";
        String LBCT_INTENT_CONNECTION_CHECK = "LBCT_INTENT_CONNECTION_CHECK";
        String LATENCY = "latency_val";
        int INITIAL_LATENCY = 111;//Supposed initial latency
        int DEF_LATENCY = -1;


        //New Majoor Appp Events
        String EVENT_JOIN_ROOM = "joinRoom";
        String EVENT_GET_MESSAGES = "get_all_rider_user_chat";
        String EVENT_SEND_MESSAGE = "sendMessage";
        String EVENT_RECEIVE_MESSAGE = "receiveMessage";
        String EVENT_READ_MESSAGE = "readMessages";
        String EVENT_UNREAD_COUNT = "read_unread_count";
        String EVENT_RESPONSE_UNREAD_COUNT = "response_read_unread_count";
        String EVENT_TRACKING_RIDE = "user_tracking_ride";
        String EVENT_RIDER_STATUS = "user_tracking_rider_status";


        String MSG_TYPE_TEXT = "text";
        String MSG_TYPE_LOCATION = "location";
        String MSG_TYPE_PICTURE = "document";


        long RECONNECTION_DELAY = 5000;
        int RECONNECTION_FREQUENCY = 3;//infinite

        int NOTIFICATION_TYPE = 500;
    }


    interface ActvtyTag {
        //Activity Tags
        String AN_IntroActivity = "IntroActivity";
        String AN_MainActivity = "MainActivity";

    }

    interface ToolbarState {
        //State to show certian items in toolbar
        byte HIDDEN = 0;// title
        byte EMPTY = 1;//title, cart
        byte BACK = 2;// back, title, cart
        byte CANCEL = 3;// back, title, cancel
        byte DELETE = 4;//back,title, delete
        byte VIEWLOAN = 5;//back,title, delete
        byte LOANCONVERT = 6;
    }


    public interface LoanTypes {
        String Personal = "personal";
        String Collateral = "collateral";
        String Mortgage = "mortgage";
    }

    interface Notifications {
        //Notifications read/unread by the user
        int STATUS_UNREAD = 0;
        int STATUS_READ = 1;


        String LBCT_INTENT_REFRESH_NOTIFICATIONS = "LBCT_INTENT_REFRESH_NOTIFICATIONS";
        String LBCT_INTENT_TRACK_ORDER = "LBCT_INTENT_TRACK_ORDER";

        String PUSH_TYPE = "push_type";
        String PUSH_ORDER_ID = "push_order_id";

        int TYPE_NIL = -1;
        int TYPE_PLACED = 0;
        int TYPE_CONFIRMED = 1;
        int TYPE_OVEN = 2;
        int TYPE_READY = 3;
        int TYPE_CARRYOUT = 4;
        int TYPE_DELIVERY_ONTHEWAY = 5;//Will be fired in case of Ordertype delivery only
        int TYPE_COMPLETED = 6;
        int TYPE_ASSIGNED_TODRIVER = 7;//Will be fired in case of Ordertype delivery only
        int TYPE_ADMIN_PUSH = 8;

        String CHNL_ID_ANNOUNCEMENT = "LMF_Channel_General";
        String CHNL_ID_CHAT = "LMF_Channel_Chat";
        String CHNL_NAME_ANNOUNCEMENT = "LMF General";
        String CHNL_NAME_CHAT = "LMF_Chat";

    }

    //General Network messages
    interface NetworkMsg {
        String ERROR_PREFIX = "";//"Error: ";
        String EXCEPTION_PREFIX = "Exception:\n";
        String ERROR_NETWORK_EN = "No internet connection";
        String ERROR_NETWORK_AR = "لا يوجد اتصال بالإنترنت";
        String EXCEPTION_NETWORK_EN = "Oops! Something went wrong";
        String EXCEPTION_NETWORK_AR = "Oops! Something went wrong";
    }

    interface MsgError {
        //General App messages
        String PREFIX = "Error: ";
        String NETWORK = "Please check your Internet connection";
        String MSG_ERROR_NETWORK_EN = "No internet connection";
        String MSG_ERROR_NETWORK_AR = "لا يوجد اتصال بالإنترنت";

        String ENABLE_LOCATION = "Please enable location from your device";
        String EMAIL = "Please enter valid email";
        String MOBNUM = "Please enter valid mobile number";
        String PASSWORD_EMPTY = "Password field cannot be left empty";
        String PASSWORD_SHORT = "Please enter atleast 6 characters password";
        String PASSWORD_NOMATCH = "Both the passwords donot match";
        String CODE_EMPTY = "Please fill-in the code above, you recieved via SMS";
        String CODE_WRONG = "Please enter the correct code, you recieved via SMS";
        String CONTACTS_SYNC = "Contacts syncing faile.\nPlease retry";
    }

    interface Auth {
        String default_auth = "lms@321";
    }

}


//(["'])(\\?.)*?\1

