package com.urway.careership_android.Utils;

/**
 * Created by bilalahmed on 04/05/2018.
 * bilalahmed.cs@live.com
 */

public interface ApiMethod {

    interface GET {

        String viewTags = "mobile/viewInterestTags";
        String logout = "logout";
        String homeApi = "mobile/homeApi";
        String exploreHomeApi = "mobile/mentorShipHomeApi";
        String courseDetails = "mobile/viewCourseVideos/";
        String viewQuiz = "mobile/viewQuiz";
        String getDefaults = "mobile/getDefaults";
        String getListOfValue = "mobile/getListOfValues";
        String getSuggestedMentors = "mobile/viewSuggestedMentor";
        String viewMyMentorRequest = "mobile/viewMyMentorRequest";
        String viewMyMentor = "mobile/viewMyMentor";
        String viewMyMentee = "mobile/viewMyMentee";
        String viewMyActivities = "mobile/viewMyActivities";
        String getPose = "mobile/getRandomPose";
        String getInterestBaseUsers = "mobile/getInterestBaseUsers";
        String getAllConnectedUsers = "mobile/getAllConnectedUsers";
        String getCommunityUsers = "mobile/getCommunityUsers";
        String getInterestedUserProfile = "mobile/getInterestedUserProfile";
        String getUserDetails = "mobile/getUserDetails";
        String getGeneralQuestions = "mobile/getGeneralQuestions";

        String getMenteeRequests = "mobile/viewMenteeRequests";
        String getAllCategories = "mobile/viewAllCategories";
        String getAllRecentlyJoinedUsers = "mobile/viewAllUsers";
        String getAllCourseList = "mobile/viewAllInterestBaseCourseList";
        String deleteMyAccount = "mobile/deleteMyAccount";
        String viewAllEvents = "mobile/viewAllEvents";
        String loanCalculator = "loanCalculater";
        String getApplicationDetails = "getApplicationDetails";
        String getMyApplications = "getMyApplication";
        String getBankDetails = "getBankDetails";
        String deleteBankDetails = "deleteBankDetails";
        String getLoanInstallementPlan = "getLoanInstallmentPlan";
        String getLoanInstallementPlanDetail = "getLoanInstallmentPlanDetails";
        String getTransactionHistory = "viewTransaction";

        String getNotifications = "getNotification";
        String readNotification = "readNotification";

        String getProfile = "mobile/getProfile";
        String getSubscriptionPlans = "website/common/getSubscriptionPlans";
        String getSubscriptionStatus = "website/common/getMySubscription";

        String changeLanguage = "changeLanguage";
        String viewCollateralPartners = "viewCollateralPartners";
        String chatHomePage = "mobile/chatHomePage";
        String viewAllBlogs = "mobile/viewAllBlogs";
        String viewAllPodCasts = "mobile/viewAllPodCasts";
        String viewAllFavouritPodCasts = "mobile/viewAllFavouritePodcasts";
        String viewAllComments= "mobile/viewBlogComments";
        String chatGetLatestMessages = "mobile/chatGetLatestMessages";
    }

    interface POST {
        String signIn = "website/common/login";
        String addUser = "website/common/signUp";
        String verifyOTP = "website/common/verifyCode";
        String resendCode = "website/common/resendVerificationCode";
        String forgotPassword = "forgotPassword";

        String sendConnectRequest = "mobile/sendConnectRequest";
        String changePassword = "updatePassword";
        String addMentorForm = "mobile/addMentorForm";
        String addMenteeForm = "mobile/addMenteeForm";
        String freeTrial = "mobile/addFreeTrail";
        String updateProfile = "website/common/updateProfile";
        String contactUs = "mobile/contactUs";
        String updateSubscriptionStatus = "mobile/updateSubscriptionStatus";
        String checkEmailOrPhone = "checkEmailOrPhone";
        String addLoanApplication = "addLoanApplication";

        String checkEmail = "checkEmail";

        String addInterestTags = "mobile/addUserInterestTags";
        String addBankDetails = "addBankDetails";
        String updateBankDetails = "updateBankDetails";
        String verifyPayInstallment = "payInstallment";
        String addMissingDocument = "addMissingDocument";
        String charge = "charge";
        String submitOTP = "charge/submit_otp";
        String createSubscription = "website/common/createSubscription";
        String deleteAccount = "mobile/deleteMyAccount";
        String addRsvp = "mobile/addRSVP";
        String addBlogVoting = "mobile/addBlogVoting";
        String addBlogCommentVoting = "mobile/addBlogCommentVoting";
        String addBlogComments = "mobile/addBlogComments";
        String deleteBlogComments = "mobile/deletBlogComments";
        String updateToken = "mobile/updateToken";
        String registerReportOnUser = "mobile/registerReportOnUser";
        String addBlogFavourite = "mobile/addBlogFavourite";
        String deleteBlogCommentVoting = "mobile/deleteBlogCommentVoting";
        String addPoseImage = "mobile/addPoseImage";
        String useAccessCode = "website/common/useAccessCode";
        String connectToMentor = "mobile/connectToMentor";
        String chatUploadFile = "mobile/chatUploadFile";
        String deleteChat = "mobile/deleteChats";

    }

    interface HEADER {
        String Authorization = "Authorization";
        String Authentication = "authentication";
        String Lang = "lang";
        String Default_Auth = "mankoosha!and$";
    }

}

