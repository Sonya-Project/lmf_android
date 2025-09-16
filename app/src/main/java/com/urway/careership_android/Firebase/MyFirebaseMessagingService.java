package com.urway.careership_android.Firebase;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.MainActivity;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;

import java.util.Map;


public class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static final String TAG = "FCMSERVICE";
    PendingIntent pendingIntent;
    NotificationManager notificationManager;
    NotificationCompat.Builder summaryNotificationBuilder;
    int bundleNotificationId = 100;

    @Override
    public void onNewToken(@NonNull String token) {
        super.onNewToken(token);
        Log.d(TAG, "onNewToken: "+token.toString());
        AppConfig.getInstance().saveFCMDeviceToken(token);

    }

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Map<String, String> data = remoteMessage.getData();
//        Log.d(TAG, "onMessageReceived: "+remoteMessage.getNotification().getBody());
        Log.d(TAG, "onMessageReceived: "+remoteMessage.getData().toString());
        if (data != null) {

        }
        // TODO: Handle FCM messages here.
        // If the application is in the foreground handle both data and notification messages here.
        // Also if you intend on generating your own notifications as a result of a received FCM
        // message, here is where that should be initiated.
        String strOfferId = "", strLinkKey = "";
        if (remoteMessage.getNotification() != null &&
                remoteMessage.getNotification().getBody() != null) {

//            Log.d(TAG, "onMessageReceived: "+remoteMessage.getData().toString());

            String title = remoteMessage.getData().get("title");
            String message = remoteMessage.getData().get("body");
            String type = remoteMessage.getData().get("type");

            addNotification(message, title, type);
        }
    }

    private void addNotification(String message, String _title, String type) {

        if(type!= null && type.equalsIgnoreCase("chat")){
            _title = "Chat Message";
        }
        AppConfig.getInstance().nFCMCounter++;
        // Add as notification
        NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this)
                        .setSmallIcon(getNotificationIcon())
                        .setContentTitle(_title)
                        .setTicker(_title)
                        .setAutoCancel(true)
                        .setSound(defaultSoundUri)
                        .setContentText(message);
        Intent notificationIntent = new Intent(this, MainActivity.class);
        notificationIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        notificationIntent.putExtra("key_notif_type", type);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            pendingIntent = PendingIntent.getActivity(
                    getApplication(),
                    AppConfig.getInstance().nFCMCounter,
                    notificationIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );
        } else {
            pendingIntent = PendingIntent.getActivity(
                    getApplication(),
                    AppConfig.getInstance().nFCMCounter,
                    notificationIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT
            );
        }
        builder.setContentIntent(pendingIntent);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    AppConstt.Notifications.CHNL_ID_ANNOUNCEMENT, AppConstt.Notifications.CHNL_NAME_ANNOUNCEMENT,
                    NotificationManager.IMPORTANCE_HIGH);
            AudioAttributes audioAttributes = new AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .build();
            channel.setDescription(message);
            channel.setShowBadge(true);
            channel.canShowBadge();
            channel.enableLights(true);
            channel.setLightColor(Color.RED);
            channel.enableVibration(true);
            channel.setSound(defaultSoundUri, audioAttributes);
            channel.setVibrationPattern(new long[]{100, 200, 300, 400, 500});
            manager.createNotificationChannel(channel);
            builder.setChannelId(AppConstt.Notifications.CHNL_ID_ANNOUNCEMENT);
        }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP)
            builder.setColor(getResources().getColor(R.color.red));
        manager.notify(AppConfig.getInstance().nFCMCounter, builder.build());

        if(type!=null &&type.equalsIgnoreCase("chat"))
            sendLocalBCUUserHoldStatus();
    }

    private void addNotificationGroup(String message, String _title, String offer_id, String _linkKey) {
        //  Create Notification
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        // Notification Group Key
        String groupKey = "bundle_notification_" + bundleNotificationId;

        //  Notification Group click intent
        Intent resultIntent = new Intent(this, MainActivity.class);
        resultIntent.putExtra("offer_id", offer_id);
        resultIntent.putExtra("link_key", _linkKey);
        resultIntent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent resultPendingIntent = PendingIntent.getActivity(this, bundleNotificationId,
                resultIntent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        // We need to update the bundle notification every time a new notification comes up
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel groupChannel = new NotificationChannel(AppConstt.Notifications.CHNL_ID_CHAT, AppConstt.Notifications.CHNL_NAME_CHAT, NotificationManager.IMPORTANCE_HIGH);
            notificationManager.createNotificationChannel(groupChannel);
            NotificationChannel channel = new NotificationChannel(AppConstt.Notifications.CHNL_ID_ANNOUNCEMENT, AppConstt.Notifications.CHNL_NAME_ANNOUNCEMENT, NotificationManager.IMPORTANCE_DEFAULT);
            notificationManager.createNotificationChannel(channel);
        }
        summaryNotificationBuilder = new NotificationCompat.Builder(this, AppConstt.Notifications.CHNL_ID_CHAT)
                .setGroup(groupKey)
                .setGroupSummary(true)
                .setSmallIcon(getNotificationIcon())
                .setContentTitle(_title)
                .setTicker(_title)
                .setAutoCancel(true)
                .setSound(defaultSoundUri)
                .setContentText(message)
                .setContentIntent(resultPendingIntent);


//        if (AppConfig.getInstance().singleNotificationId == bundleNotificationId)
//            AppConfig.getInstance().singleNotificationId = bundleNotificationId + 1;
//        else
//            AppConfig.getInstance().singleNotificationId++;


        //  Individual notification click intent
        resultIntent = new Intent(this, MainActivity.class);
        resultIntent.putExtra("offer_id", offer_id);
        resultIntent.putExtra("link_key", _linkKey);
        resultIntent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        resultPendingIntent = PendingIntent.getActivity(this, AppConfig.getInstance().nFCMCounter,
                resultIntent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);


        NotificationCompat.Builder notification = new NotificationCompat.Builder(this, AppConstt.Notifications.CHNL_ID_ANNOUNCEMENT)
                .setGroup(groupKey)
                .setSmallIcon(getNotificationIcon())
                .setContentTitle(_title)
                .setTicker(_title)
                .setAutoCancel(true)
                .setSound(defaultSoundUri)
                .setContentText(message)
                .setGroupSummary(false)
                .setContentIntent(resultPendingIntent);

        Log.d(TAG, "bundle id: " + AppConfig.getInstance().singleNotificationId + "   " + bundleNotificationId);
        notificationManager.notify(AppConfig.getInstance().singleNotificationId, notification.build());
        notificationManager.notify(bundleNotificationId, summaryNotificationBuilder.build());


    }

    private int getNotificationIcon() {
        boolean useWhiteIcon = (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP);
        return useWhiteIcon ? R.mipmap.ic_launcher : R.mipmap.ic_launcher;
    }

    private void sendLocalBCUUserHoldStatus() {
        //Send a local broadcast for Notifications/Alerts  Screen
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
        Intent localBCTIntent = new Intent("key_broadcast_badge");
        localBroadcastManager.sendBroadcast(localBCTIntent);
    }
}