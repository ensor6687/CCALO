package com.twca.twid.client;

import com.adobe.phonegap.push.PushConstants;
import com.twca.twid.client.b;
import java.lang.reflect.Array;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class b<B extends b, V> {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, V> f127a;

    public static class a<V> extends b<a<V>, List<Map<String, V>>> {
        public final ArrayList b;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            this.f127a.put("certs", arrayList);
        }
    }

    /* renamed from: com.twca.twid.client.b$b, reason: collision with other inner class name */
    public static class C0049b<C extends C0049b> extends b<C, String> {
        public C0049b() {
        }

        public /* synthetic */ C0049b(int i) {
            this();
        }

        public final C a(int i) {
            this.f127a.put(PushConstants.CHANNEL_STATE, String.valueOf(i));
            return this;
        }

        public final C a(String str) {
            this.f127a.put("certb64", str);
            return this;
        }

        public final C a(Date date) {
            Map<String, V> map = this.f127a;
            int i = com.twca.twid.util.l.f203a;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.TAIWAN);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Taipei"));
            map.put("nta", simpleDateFormat.format(date));
            return this;
        }

        public final C b(String str) {
            this.f127a.put("certfinger", str);
            return this;
        }

        public final C b(Date date) {
            Map<String, V> map = this.f127a;
            int i = com.twca.twid.util.l.f203a;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", Locale.TAIWAN);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Taipei"));
            map.put("ntb", simpleDateFormat.format(date));
            return this;
        }

        public final C c(String str) {
            this.f127a.put("certname", str);
            return this;
        }

        public final C d(String str) {
            this.f127a.put("cn", str);
            return this;
        }

        public final C e(String str) {
            this.f127a.put("issdn", str);
            return this;
        }

        public final C f(String str) {
            this.f127a.put("sn", str);
            return this;
        }

        public final C g(String str) {
            this.f127a.put("subdn", str);
            return this;
        }
    }

    public static class c extends C0049b<c> {
        public c() {
            super(0);
        }
    }

    public static class d extends C0049b<d> {
        public d() {
            super(0);
        }
    }

    public static class e extends C0049b<e> {
        public e() {
            super(0);
        }

        public final e h(String str) {
            this.f127a.put("signature", str);
            return this;
        }
    }

    public static class f<B extends f> extends b<B, Long> {
    }

    public static class g<C extends g> extends b<C, Object> {
    }

    public b() {
        this.f127a = new HashMap();
    }

    public b(Map<String, V> map) {
        this.f127a = map;
    }

    public static Object a(Object obj) throws JSONException {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        if (obj instanceof Collection) {
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = ((Collection) obj).iterator();
            while (it2.hasNext()) {
                jSONArray.put(a(it2.next()));
            }
            return jSONArray;
        }
        if (obj.getClass().isArray()) {
            JSONArray jSONArray2 = new JSONArray();
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                jSONArray2.put(a(Array.get(obj, i)));
            }
            return jSONArray2;
        }
        if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw new NullPointerException("key == null");
                }
                jSONObject.put(str, a(entry.getValue()));
            }
            return jSONObject;
        }
        if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
            if (obj.getClass().getPackage().getName().startsWith("java.")) {
                return obj.toString();
            }
            return JSONObject.NULL;
        }
        return obj;
    }

    public final String toString() {
        return new JSONObject(this.f127a).toString();
    }
}
