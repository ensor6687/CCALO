package de.appplant.cordova.plugin.notification;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import de.appplant.cordova.plugin.notification.Notification;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Manager {
    private Context context;

    private Manager(Context context) {
        this.context = context;
    }

    public static Manager getInstance(Context context) {
        return new Manager(context);
    }

    public Notification schedule(JSONObject jSONObject, Class<?> cls) {
        return schedule(new Options(this.context).parse(jSONObject), cls);
    }

    public Notification schedule(Options options, Class<?> cls) {
        Notification notificationBuild = new Builder(options).setTriggerReceiver(cls).build();
        notificationBuild.schedule();
        return notificationBuild;
    }

    public Notification update(int i, JSONObject jSONObject, Class<?> cls) throws JSONException {
        Notification notification = get(i);
        if (notification == null) {
            return null;
        }
        notification.cancel();
        JSONObject jSONObjectMergeJSONObjects = mergeJSONObjects(notification.getOptions().getDict(), jSONObject);
        try {
            jSONObjectMergeJSONObjects.put("updated", true);
        } catch (JSONException unused) {
        }
        return schedule(jSONObjectMergeJSONObjects, cls);
    }

    public Notification clear(int i) {
        Notification notification = get(i);
        if (notification != null) {
            notification.clear();
        }
        return notification;
    }

    public Notification cancel(int i) {
        Notification notification = get(i);
        if (notification != null) {
            notification.cancel();
        }
        return notification;
    }

    public void clearAll() {
        Iterator<Notification> it2 = getAll().iterator();
        while (it2.hasNext()) {
            it2.next().clear();
        }
        getNotMgr().cancelAll();
    }

    public void cancelAll() {
        Iterator<Notification> it2 = getAll().iterator();
        while (it2.hasNext()) {
            it2.next().cancel();
        }
        getNotMgr().cancelAll();
    }

    public List<Integer> getIds() {
        Set<String> setKeySet = getPrefs().getAll().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            try {
                arrayList.add(Integer.valueOf(Integer.parseInt(it2.next())));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    public List<Integer> getIdsByType(Notification.Type type) {
        List<Notification> all = getAll();
        ArrayList arrayList = new ArrayList();
        for (Notification notification : all) {
            if (notification.getType() == type) {
                arrayList.add(Integer.valueOf(notification.getId()));
            }
        }
        return arrayList;
    }

    public List<Notification> getByIds(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = list.iterator();
        while (it2.hasNext()) {
            Notification notification = get(it2.next().intValue());
            if (notification != null) {
                arrayList.add(notification);
            }
        }
        return arrayList;
    }

    public List<Notification> getAll() {
        return getByIds(getIds());
    }

    public List<Notification> getByType(Notification.Type type) {
        List<Notification> all = getAll();
        ArrayList arrayList = new ArrayList();
        if (type == Notification.Type.ALL) {
            return all;
        }
        for (Notification notification : all) {
            if (notification.getType() == type) {
                arrayList.add(notification);
            }
        }
        return arrayList;
    }

    public List<Notification> getBy(Notification.Type type, List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = list.iterator();
        while (it2.hasNext()) {
            Notification notification = get(it2.next().intValue());
            if (notification != null && notification.isScheduled()) {
                arrayList.add(notification);
            }
        }
        return arrayList;
    }

    public boolean exist(int i) {
        return get(i) != null;
    }

    public boolean exist(int i, Notification.Type type) {
        Notification notification = get(i);
        return notification != null && notification.getType() == type;
    }

    public List<JSONObject> getOptions() {
        return getOptionsById(getIds());
    }

    public List<JSONObject> getOptionsById(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = list.iterator();
        while (it2.hasNext()) {
            Notification notification = get(it2.next().intValue());
            if (notification != null) {
                arrayList.add(notification.getOptions().getDict());
            }
        }
        return arrayList;
    }

    public List<JSONObject> getOptionsByType(Notification.Type type) {
        ArrayList arrayList = new ArrayList();
        Iterator<Notification> it2 = getByType(type).iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().getOptions().getDict());
        }
        return arrayList;
    }

    public List<JSONObject> getOptionsBy(Notification.Type type, List<Integer> list) {
        if (type == Notification.Type.ALL) {
            return getOptionsById(list);
        }
        ArrayList arrayList = new ArrayList();
        for (Notification notification : getByIds(list)) {
            if (notification.getType() == type) {
                arrayList.add(notification.getOptions().getDict());
            }
        }
        return arrayList;
    }

    public Notification get(int i) {
        Map<String, ?> all = getPrefs().getAll();
        String string = Integer.toString(i);
        if (!all.containsKey(string)) {
            return null;
        }
        try {
            return new Builder(this.context, new JSONObject(all.get(string).toString())).build();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private JSONObject mergeJSONObjects(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.opt(next));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    private SharedPreferences getPrefs() {
        return this.context.getSharedPreferences("LocalNotification", 0);
    }

    private NotificationManager getNotMgr() {
        return (NotificationManager) this.context.getSystemService("notification");
    }
}
