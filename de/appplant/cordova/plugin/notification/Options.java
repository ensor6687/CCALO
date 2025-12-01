package de.appplant.cordova.plugin.notification;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.view.ViewCompat;
import com.adobe.phonegap.push.PushConstants;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Options {
    static final String EXTRA = "NOTIFICATION_OPTIONS";
    private final AssetUtil assets;
    private final Context context;
    private JSONObject options = new JSONObject();
    private long interval = 0;

    public Options(Context context) {
        this.context = context;
        this.assets = AssetUtil.getInstance(context);
    }

    public Options parse(JSONObject jSONObject) throws JSONException {
        this.options = jSONObject;
        parseInterval();
        parseAssets();
        return this;
    }

    private void parseInterval() {
        String lowerCase = this.options.optString("every").toLowerCase();
        if (lowerCase.isEmpty()) {
            this.interval = 0L;
            return;
        }
        if (lowerCase.equals("second")) {
            this.interval = 1000L;
            return;
        }
        if (lowerCase.equals("minute")) {
            this.interval = 60000L;
            return;
        }
        if (lowerCase.equals("hour")) {
            this.interval = 3600000L;
            return;
        }
        if (lowerCase.equals("day")) {
            this.interval = 86400000L;
            return;
        }
        if (lowerCase.equals("week")) {
            this.interval = 604800000L;
            return;
        }
        if (lowerCase.equals("month")) {
            this.interval = 2678400000L;
            return;
        }
        if (lowerCase.equals("quarter")) {
            this.interval = 7884000000L;
            return;
        }
        if (lowerCase.equals("year")) {
            this.interval = 31536000000L;
            return;
        }
        try {
            this.interval = Integer.parseInt(lowerCase) * 60000;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void parseAssets() throws JSONException {
        if (!this.options.has("iconUri") || this.options.optBoolean("updated")) {
            Uri uri = this.assets.parse(this.options.optString(PushConstants.ICON, "res://icon"));
            Uri sound = this.assets.parseSound(this.options.optString(PushConstants.SOUND, null));
            try {
                this.options.put("iconUri", uri.toString());
                this.options.put("soundUri", sound.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public Context getContext() {
        return this.context;
    }

    public JSONObject getDict() {
        return this.options;
    }

    public String getText() {
        return this.options.optString("text", "");
    }

    public long getRepeatInterval() {
        return this.interval;
    }

    public int getBadgeNumber() {
        return this.options.optInt(PushConstants.BADGE, 0);
    }

    public Boolean isOngoing() {
        return Boolean.valueOf(this.options.optBoolean(PushConstants.ONGOING, false));
    }

    public Boolean isAutoClear() {
        return Boolean.valueOf(this.options.optBoolean("autoClear", false));
    }

    public Integer getId() {
        return Integer.valueOf(this.options.optInt(PushConstants.CHANNEL_ID, 0));
    }

    public String getIdStr() {
        return getId().toString();
    }

    public Date getTriggerDate() {
        return new Date(getTriggerTime());
    }

    public long getTriggerTime() {
        return this.options.optLong("at", 0L) * 1000;
    }

    public String getTitle() {
        String strOptString = this.options.optString("title", "");
        return strOptString.isEmpty() ? this.context.getApplicationInfo().loadLabel(this.context.getPackageManager()).toString() : strOptString;
    }

    public int getLedColor() {
        String strOptString = this.options.optString("led", null);
        if (strOptString == null) {
            return 0;
        }
        return Integer.parseInt(strOptString, 16) + ViewCompat.MEASURED_STATE_MASK;
    }

    public int getColor() {
        String strOptString = this.options.optString("color", null);
        if (strOptString == null) {
            return 0;
        }
        return Integer.parseInt(strOptString, 16) + ViewCompat.MEASURED_STATE_MASK;
    }

    public Uri getSoundUri() {
        try {
            return Uri.parse(this.options.optString("soundUri"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Bitmap getIconBitmap() {
        try {
            return this.assets.getIconFromUri(Uri.parse(this.options.optString("iconUri")));
        } catch (Exception e) {
            e.printStackTrace();
            return this.assets.getIconFromDrawable(PushConstants.ICON);
        }
    }

    public int getIcon() {
        int resIdForDrawable = this.assets.getResIdForDrawable(this.options.optString(PushConstants.ICON, ""));
        if (resIdForDrawable == 0) {
            resIdForDrawable = getSmallIcon();
        }
        return resIdForDrawable == 0 ? R.drawable.ic_popup_reminder : resIdForDrawable;
    }

    public int getSmallIcon() {
        return this.assets.getResIdForDrawable(this.options.optString("smallIcon", ""));
    }

    public int getPriority() {
        return this.options.optBoolean(PushConstants.FOREGROUND) ? 2 : -2;
    }

    public String toString() {
        return this.options.toString();
    }
}
