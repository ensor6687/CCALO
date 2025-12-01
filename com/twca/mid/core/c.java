package com.twca.mid.core;

import androidx.exifinterface.media.ExifInterface;
import com.twca.mid.cert.j;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public enum c implements com.twca.android.task.e {
    SUCCESS("成功", 0),
    SUCCESS_NEW("成功", 1),
    EXCEPTION_ERR("例外錯誤訊息", 2),
    ENV_NO_REQ_PERM_ERR("執行的權限不足，請先允許開放權限。", 3),
    ENV_ROOTED_DEVICE_ERR("不支援已JB或Root的行動裝置", 4),
    ENV_CONNECT_WIFI_ERR("請關閉WiFi網路，改用4G網路。", 5),
    ENV_CONNECT_MOBILE_NETWORK_ERR("行動網路未連線，請開啟4G網路。", 6),
    ENV_UNSUPPORTED_SIM_ERR("使用的電信網路或漫遊網路不支援", 7),
    ENV_GEN_CONNECTION_ERR("一般連線異常", 8),
    ENV_SET_TLS_ERR("設定TLS異常", 9),
    ENV_REQ_TYPE_ERR("請求類型異常", 10),
    ENV_GET_DEVICE_INFO_ERR("獲取裝置資訊異常", 11),
    ENV_KEYGUARD_SERVICE_ERR("裝置解鎖異常", 12),
    AAA_PARSE_PROFILE_ERR("下載資訊midProfile讀取失敗，請重新操作。", 13),
    AAA_DECRYPT_PROFILE_ERR("下載資訊midProfile驗證失敗，請重新操作。", 14),
    AAA_NETWORK_ERR("電信業者連線失敗，請確認網路連線後重新操作。", 15),
    AAA_GET_TOKEN_ERR("電信業者驗證失敗", 16),
    AAA_ALL_SIM_ERR("電信業者驗證失敗(雙卡機中2張SIM卡皆失敗)，", 17),
    AAA_GET_TOKEN_ERR_WITH_ROAMING("電信業者驗證失敗，漫遊服務不支援。", 18),
    /* JADX INFO: Fake field, exist only in values array */
    AAA_TST_CIPHER_ERR("無法解析台星公鑰", 19),
    AAA_APTG_GET_IP_ERR("電信取IP/Port連線失敗", 20),
    AAA_APTG_IP_FORMAT_ERR("電信取IP/Port非預期格式", 21),
    MID_NO_DEVICE_LOCK("需要裝置解鎖驗證，請設置後重新操作。", 22),
    MID_CANCEL_INTERVENTION_ERR("裝置解鎖驗證取消，請重新操作。", 23),
    MID_NETWORK_ERR("TWID Portal連線失敗，請確認網路連線後重新操作。", 24),
    MID_PORTAL_TIMEOUT("TWID Portal連線失敗，TIMEOUT。", 25),
    MID_PARSE_RESPONSE_ERR("TWID Portal訊息無效，請稍後再試。", 26),
    MID_MISMATCH_INFO_ERR("TWID Portal服務異常，請稍後再試。", 27),
    MID_EMPTY_ID_ERR("未提供正確的身分證字號", 28),
    MID_EMPTY_MSISDN_ERR("未提供電話號碼", 29),
    SDK_ERROR("未預期錯誤", 30),
    SDK_CANCEL("取消", 31),
    PORTAL_NO_ACTION("作業異常，未確認憑證狀態，請重新操作。", 32),
    PORTAL_NO_NEED_TO_DO_CERT("作業異常，無需進行憑證作業，請重新操作。", 33),
    PORTAL_INVALID_PARAM("作業異常，參數錯誤，請重新操作。", 34),
    IDPAAS_NO_CERT_GEN_GERTTX("無憑證，生成 CertTx。", 35),
    TWID_OK("", 36),
    M,
    SDK_COMBINED_ERRNO("", 38);


    /* renamed from: a, reason: collision with root package name */
    public String f69a;
    public String b;

    c(c cVar) {
        this.f69a = cVar.f69a;
        this.b = cVar.b;
    }

    c(String str, int i) {
        this.f69a = str;
        this.b = str;
    }

    public static c a(c cVar) {
        c cVar2;
        StringBuilder sb;
        if (j.e != 1) {
            cVar2 = SDK_COMBINED_ERRNO;
            sb = new StringBuilder(ExifInterface.LATITUDE_SOUTH);
        } else {
            if (cVar.f69a.equals(SUCCESS.f69a)) {
                return SUCCESS_NEW;
            }
            cVar2 = SDK_COMBINED_ERRNO;
            sb = new StringBuilder("113");
        }
        cVar2.f69a = sb.append(cVar.f69a).toString();
        c cVar3 = SDK_COMBINED_ERRNO;
        cVar3.b = cVar.b;
        return cVar3;
    }

    public static void a(String str, String str2) {
        c cVar;
        StringBuilder sb;
        if (j.e != 1) {
            cVar = SDK_COMBINED_ERRNO;
            sb = new StringBuilder("N");
        } else {
            cVar = SDK_COMBINED_ERRNO;
            sb = new StringBuilder("160");
        }
        cVar.f69a = sb.append(str).toString();
        SDK_COMBINED_ERRNO.b = new String(str2);
    }

    @Override // com.twca.android.task.e
    public final String a() {
        return new String(this.f69a);
    }

    @Override // com.twca.android.task.e
    public final String b() {
        return new String(this.b);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "Errno{name='" + name() + "', code='" + a() + "', msg='" + b() + "'}";
    }
}
