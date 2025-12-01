package de.appplant.cordova.plugin.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Builder {
    private Class<?> clearReceiver = ClearReceiver.class;
    private Class<?> clickActivity = ClickActivity.class;
    private final Context context;
    private final Options options;
    private Class<?> triggerReceiver;

    public Builder(Context context, JSONObject jSONObject) {
        this.context = context;
        this.options = new Options(context).parse(jSONObject);
    }

    public Builder(Options options) {
        this.context = options.getContext();
        this.options = options;
    }

    public Builder setTriggerReceiver(Class<?> cls) {
        this.triggerReceiver = cls;
        return this;
    }

    public Builder setClearReceiver(Class<?> cls) {
        this.clearReceiver = cls;
        return this;
    }

    public Builder setClickActivity(Class<?> cls) {
        this.clickActivity = cls;
        return this;
    }

    public Notification build() {
        Uri soundUri = this.options.getSoundUri();
        int smallIcon = this.options.getSmallIcon();
        int ledColor = this.options.getLedColor();
        NotificationCompat.Builder color = new NotificationCompat.Builder(this.context).setDefaults(0).setContentTitle(this.options.getTitle()).setContentText(this.options.getText()).setNumber(this.options.getBadgeNumber()).setTicker(this.options.getText()).setAutoCancel(this.options.isAutoClear().booleanValue()).setOngoing(this.options.isOngoing().booleanValue()).setChannelId("CTBC_PUSH_CHANNEL").setPriority(this.options.getPriority()).setColor(this.options.getColor());
        if (ledColor != 0) {
            color.setLights(ledColor, 100, 100);
        }
        if (soundUri != null) {
            color.setSound(soundUri);
        }
        if (smallIcon == 0) {
            color.setSmallIcon(this.options.getIcon());
        } else {
            color.setSmallIcon(this.options.getSmallIcon());
        }
        applyDeleteReceiver(color);
        applyContentReceiver(color);
        return new Notification(this.context, this.options, color, this.triggerReceiver);
    }

    private void applyDeleteReceiver(NotificationCompat.Builder builder) {
        if (this.clearReceiver == null) {
            return;
        }
        builder.setDeleteIntent(PendingIntent.getBroadcast(this.context, 0, new Intent(this.context, this.clearReceiver).setAction(this.options.getIdStr()).putExtra("NOTIFICATION_OPTIONS", this.options.toString()), 167772160));
    }

    private void applyContentReceiver(NotificationCompat.Builder builder) {
        if (this.clickActivity == null) {
            return;
        }
        Intent flags = new Intent(this.context, this.clickActivity).putExtra("NOTIFICATION_OPTIONS", this.options.toString()).setFlags(1073741824);
        builder.setContentIntent(PendingIntent.getActivity(this.context, new Random().nextInt(), flags, 167772160));
    }
}
