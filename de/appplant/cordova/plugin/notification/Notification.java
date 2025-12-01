package de.appplant.cordova.plugin.notification;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Notification {
    static final String PREF_KEY = "LocalNotification";
    private static Class<?> defaultReceiver = TriggerReceiver.class;
    private final NotificationCompat.Builder builder;
    private final Context context;
    private final Options options;
    private Class<?> receiver;

    public enum Type {
        ALL,
        SCHEDULED,
        TRIGGERED
    }

    protected Notification(Context context, Options options, NotificationCompat.Builder builder, Class<?> cls) {
        Class<?> cls2 = defaultReceiver;
        this.receiver = cls2;
        this.context = context;
        this.options = options;
        this.builder = builder;
        this.receiver = cls == null ? cls2 : cls;
    }

    public Context getContext() {
        return this.context;
    }

    public Options getOptions() {
        return this.options;
    }

    public int getId() {
        return this.options.getId().intValue();
    }

    public boolean isRepeating() {
        return getOptions().getRepeatInterval() > 0;
    }

    public boolean wasInThePast() {
        return new Date().after(this.options.getTriggerDate());
    }

    public boolean isScheduled() {
        return isRepeating() || !wasInThePast();
    }

    public boolean isTriggered() {
        return wasInThePast();
    }

    protected boolean isUpdate(boolean z) {
        boolean zOptBoolean = this.options.getDict().optBoolean("updated", false);
        if (!z) {
            this.options.getDict().remove("updated");
        }
        return zOptBoolean;
    }

    public Type getType() {
        return isScheduled() ? Type.SCHEDULED : Type.TRIGGERED;
    }

    public void schedule() {
        long triggerTime = this.options.getTriggerTime();
        persist();
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, 0, new Intent(this.context, this.receiver).setAction(this.options.getIdStr()).putExtra("NOTIFICATION_OPTIONS", this.options.toString()), 301989888);
        if (isRepeating()) {
            getAlarmMgr().setRepeating(0, triggerTime, this.options.getRepeatInterval(), broadcast);
        } else {
            getAlarmMgr().set(0, triggerTime, broadcast);
        }
    }

    public void clear() {
        if (!isRepeating() && wasInThePast()) {
            unpersist();
        }
        if (isRepeating()) {
            return;
        }
        getNotMgr().cancel(getId());
    }

    public void cancel() {
        getAlarmMgr().cancel(PendingIntent.getBroadcast(this.context, 0, new Intent(this.context, this.receiver).setAction(this.options.getIdStr()), 301989888));
        getNotMgr().cancel(this.options.getId().intValue());
        unpersist();
    }

    public void show() {
        showNotification();
    }

    private void showNotification() {
        getNotMgr().notify(getOptions().getId().intValue(), this.builder.build());
    }

    public int getTriggerCountSinceSchedule() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long triggerTime = this.options.getTriggerTime();
        if (!wasInThePast()) {
            return 0;
        }
        if (isRepeating()) {
            return (int) ((jCurrentTimeMillis - triggerTime) / this.options.getRepeatInterval());
        }
        return 1;
    }

    public String toString() {
        JSONObject dict = this.options.getDict();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject = new JSONObject(dict.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jSONObject.remove("firstAt");
        jSONObject.remove("updated");
        jSONObject.remove("soundUri");
        jSONObject.remove("iconUri");
        return jSONObject.toString();
    }

    private void persist() {
        SharedPreferences.Editor editorEdit = getPrefs().edit();
        editorEdit.putString(this.options.getIdStr(), this.options.toString());
        editorEdit.apply();
    }

    private void unpersist() {
        SharedPreferences.Editor editorEdit = getPrefs().edit();
        editorEdit.remove(this.options.getIdStr());
        editorEdit.apply();
    }

    private SharedPreferences getPrefs() {
        return this.context.getSharedPreferences(PREF_KEY, 0);
    }

    private NotificationManager getNotMgr() {
        return (NotificationManager) this.context.getSystemService("notification");
    }

    private AlarmManager getAlarmMgr() {
        return (AlarmManager) this.context.getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    public static void setDefaultTriggerReceiver(Class<?> cls) {
        defaultReceiver = cls;
    }
}
