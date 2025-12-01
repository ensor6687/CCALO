package org.apache.cordova.contacts;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.ContactsContract;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PermissionHelper;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qe.AbstractC0283bU;
import qe.Bf;
import qe.C0300eb;
import qe.C0317gZ;
import qe.C0333iU;
import qe.C0388nq;
import qe.C0470xS;
import qe.C0478xe;
import qe.C0495yd;
import qe.GZ;
import qe.Lq;
import qe.ServiceConnectionC0361kT;
import qe.TL;
import qe.XW;
import qe.Xe;
import qe.Xr;
import qe.ZK;
import qe.qd;
import qe.uq;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class ContactManager extends CordovaPlugin {
    private static final int CONTACT_PICKER_RESULT = 1000;
    public static final int INVALID_ARGUMENT_ERROR = 1;
    public static final int IO_ERROR = 4;
    private static final String LOG_TAG;
    public static final int NOT_SUPPORTED_ERROR = 5;
    public static final int OPERATION_CANCELLED_ERROR = 6;
    public static final int PENDING_OPERATION_ERROR = 3;
    public static final int PERMISSION_DENIED_ERROR = 20;
    public static final int PICK_REQ_CODE = 3;
    public static final String READ;
    public static final int REMOVE_REQ_CODE = 2;
    public static final int SAVE_REQ_CODE = 1;
    public static final int SEARCH_REQ_CODE = 0;
    public static final int TIMEOUT_ERROR = 2;
    public static final int UNKNOWN_ERROR = 0;
    public static final String WRITE;
    public static String[] permissions = null;
    private CallbackContext callbackContext;
    private ContactAccessor contactAccessor;
    private JSONArray executeArgs;

    static {
        int i = (1550914759 | 2123838789) & ((~1550914759) | (~2123838789));
        WRITE = C0470xS.kU("y\b~\u000e\f\u0007\u0003M\u0011\u0007\u0015\u0011\u000e\u0019\u001a\u0011\u0018\u0018X\u0003~v\u0003t\u0010t\u0002\u0002\tvy\f\f", (short) (Xe.UU() ^ ((i | (-585510861)) & ((~i) | (~(-585510861))))));
        int iUU = C0478xe.UU();
        int i2 = 1375214629 ^ (-1606218555);
        int i3 = ((~i2) & iUU) | ((~iUU) & i2);
        int i4 = (1121993927 | (-1121999054)) & ((~1121993927) | (~(-1121999054)));
        short sUU = (short) (qd.UU() ^ i3);
        int iUU2 = qd.UU();
        READ = C0388nq.GU("2>3@<5/w9-93.76+0.l\u0010\u0002|~\u0019{\u0007\u0005\nuv\u0007\u0005", sUU, (short) ((iUU2 | i4) & ((~iUU2) | (~i4))));
        int iUU3 = ZK.UU() ^ (((~(-55469797)) & 1631525929) | ((~1631525929) & (-55469797)));
        int iUU4 = qd.UU();
        short s = (short) ((iUU4 | iUU3) & ((~iUU4) | (~iUU3)));
        int[] iArr = new int["R\u007f\u007f\u0007tw\n6h\u000e~\r\u0015".length()];
        Xr xr = new Xr("R\u007f\u007f\u0007tw\n6h\u000e~\r\u0015");
        int i5 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i6 = (s & s) + (s | s);
            int i7 = i5;
            while (i7 != 0) {
                int i8 = i6 ^ i7;
                i7 = (i6 & i7) << 1;
                i6 = i8;
            }
            iArr[i5] = abstractC0283bUUU.kj(iBj - i6);
            i5++;
        }
        LOG_TAG = new String(iArr, 0, i5);
    }

    private void pickContactAsync() {
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.contacts.ContactManager.4
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v12, types: [int] */
            @Override // java.lang.Runnable
            public void run() {
                short sUU = (short) (C0478xe.UU() ^ (-22377));
                int[] iArr = new int["s\u007ft\u0002}vp9sw|lty2d\u0006\u0016\n\u000f\rKld]d".length()];
                Xr xr = new Xr("s\u007ft\u0002}vp9sw|lty2d\u0006\u0016\n\u000f\rKld]d");
                short s = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    iArr[s] = abstractC0283bUUU.kj(((sUU | s) & ((~sUU) | (~s))) + abstractC0283bUUU.bj(iHm));
                    s = (s & 1) + (s | 1);
                }
                this.f221cordova.startActivityForResult(this, new Intent(new String(iArr, 0, s), ContactsContract.Contacts.CONTENT_URI), 1000);
            }
        });
    }

    private void remove(JSONArray jSONArray) throws JSONException {
        final String string = jSONArray.getString(0);
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.contacts.ContactManager.1
            @Override // java.lang.Runnable
            public void run() {
                if (ContactManager.this.contactAccessor.remove(string)) {
                    ContactManager.this.callbackContext.success();
                } else {
                    ContactManager.this.callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, 0));
                }
            }
        });
    }

    private void save(JSONArray jSONArray) throws JSONException {
        final JSONObject jSONObject = jSONArray.getJSONObject(0);
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.contacts.ContactManager.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject contactById;
                String strSave = ContactManager.this.contactAccessor.save(jSONObject);
                if (strSave != null) {
                    try {
                        contactById = ContactManager.this.contactAccessor.getContactById(strSave);
                    } catch (JSONException e) {
                        int iUU = GZ.UU();
                        LOG.e(ServiceConnectionC0361kT.gU("8cafRSc\u000e>aP\\b", (short) ((iUU | 441) & ((~iUU) | (~441)))), C0317gZ.KU("\u001a\"\u001d\u001bk1+24t", (short) (qd.UU() ^ (-15839))), e);
                    }
                } else {
                    contactById = null;
                }
                if (contactById != null) {
                    ContactManager.this.callbackContext.success(contactById);
                } else {
                    ContactManager.this.callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, 0));
                }
            }
        });
    }

    private void search(JSONArray jSONArray) throws JSONException {
        final JSONArray jSONArray2 = jSONArray.getJSONArray(0);
        final JSONObject jSONObject = jSONArray.get(1) == null ? null : jSONArray.getJSONObject(1);
        this.f221cordova.getThreadPool().execute(new Runnable() { // from class: org.apache.cordova.contacts.ContactManager.3
            @Override // java.lang.Runnable
            public void run() {
                ContactManager.this.callbackContext.success(ContactManager.this.contactAccessor.search(jSONArray2, jSONObject));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v58, types: [int] */
    /* JADX WARN: Type inference failed for: r0v76, types: [int] */
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        this.callbackContext = callbackContext;
        this.executeArgs = jSONArray;
        String str2 = Build.VERSION.RELEASE;
        short sUU = (short) (Bf.UU() ^ (-13365));
        int iUU = Bf.UU();
        if (str2.startsWith(XW.jU("dR", sUU, (short) (((~(-22642)) & iUU) | ((~iUU) & (-22642)))))) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, 5));
            return true;
        }
        if (this.contactAccessor == null) {
            this.contactAccessor = new ContactAccessorSdk5(this.f221cordova);
        }
        int iUU2 = C0478xe.UU();
        boolean zEquals = str.equals(uq.vU("tgdvhn", (short) (((~(-19169)) & iUU2) | ((~iUU2) & (-19169)))));
        int iUU3 = C0333iU.UU();
        short s = (short) ((iUU3 | 21250) & ((~iUU3) | (~21250)));
        short sUU2 = (short) (C0333iU.UU() ^ 31223);
        int[] iArr = new int["\u001b:2Q0\u001f\u0018\u0017WB4A>Z[gj?|*OLAA3DQ][CEF".length()];
        Xr xr = new Xr("\u001b:2Q0\u001f\u0018\u0017WB4A>Z[gj?|*OLAA3DQ][CEF");
        short s2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            int i = s2 * sUU2;
            iArr[s2] = abstractC0283bUUU.kj(iBj - ((i | s) & ((~i) | (~s))));
            int i2 = 1;
            while (i2 != 0) {
                int i3 = s2 ^ i2;
                i2 = (s2 & i2) << 1;
                s2 = i3 == true ? 1 : 0;
            }
        }
        String str3 = new String(iArr, 0, s2);
        if (!zEquals) {
            short sUU3 = (short) (ZK.UU() ^ 4196);
            int iUU4 = ZK.UU();
            short s3 = (short) ((iUU4 | 31582) & ((~iUU4) | (~31582)));
            int[] iArr2 = new int["J9O?".length()];
            Xr xr2 = new Xr("J9O?");
            short s4 = 0;
            while (xr2.zm()) {
                int iHm2 = xr2.hm();
                AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                iArr2[s4] = abstractC0283bUUU2.kj((abstractC0283bUUU2.bj(iHm2) - ((sUU3 & s4) + (sUU3 | s4))) - s3);
                s4 = (s4 & 1) + (s4 | 1);
            }
            boolean zEquals2 = str.equals(new String(iArr2, 0, s4));
            int iUU5 = qd.UU();
            short s5 = (short) ((iUU5 | (-14839)) & ((~iUU5) | (~(-14839))));
            int[] iArr3 = new int["htivrke.ocoidmlafd#KE;E5N1<:?+,<:".length()];
            Xr xr3 = new Xr("htivrke.ocoidmlafd#KE;E5N1<:?+,<:");
            int i4 = 0;
            while (xr3.zm()) {
                int iHm3 = xr3.hm();
                AbstractC0283bU abstractC0283bUUU3 = AbstractC0283bU.UU(iHm3);
                int iBj2 = abstractC0283bUUU3.bj(iHm3);
                int i5 = s5 + s5;
                int i6 = s5;
                while (i6 != 0) {
                    int i7 = i5 ^ i6;
                    i6 = (i5 & i6) << 1;
                    i5 = i7;
                }
                int i8 = (i5 & i4) + (i5 | i4);
                while (iBj2 != 0) {
                    int i9 = i8 ^ iBj2;
                    iBj2 = (i8 & iBj2) << 1;
                    i8 = i9;
                }
                iArr3[i4] = abstractC0283bUUU3.kj(i8);
                i4 = (i4 & 1) + (i4 | 1);
            }
            String str4 = new String(iArr3, 0, i4);
            if (!zEquals2) {
                int iUU6 = Bf.UU();
                if (!str.equals(Lq.xU("\u0007)#\u0006\u001dX", (short) (((~(-25302)) & iUU6) | ((~iUU6) & (-25302)))))) {
                    int iUU7 = ZK.UU();
                    short s6 = (short) (((~4264) & iUU7) | ((~iUU7) & 4264));
                    int iUU8 = ZK.UU();
                    short s7 = (short) (((~28593) & iUU8) | ((~iUU8) & 28593));
                    int[] iArr4 = new int["fXImn3\u0016-\u0018\n\u0002".length()];
                    Xr xr4 = new Xr("fXImn3\u0016-\u0018\n\u0002");
                    short s8 = 0;
                    while (xr4.zm()) {
                        int iHm4 = xr4.hm();
                        AbstractC0283bU abstractC0283bUUU4 = AbstractC0283bU.UU(iHm4);
                        int iBj3 = abstractC0283bUUU4.bj(iHm4);
                        short s9 = C0495yd.UU[s8 % C0495yd.UU.length];
                        int i10 = s8 * s7;
                        int i11 = s6;
                        while (i11 != 0) {
                            int i12 = i10 ^ i11;
                            i11 = (i10 & i11) << 1;
                            i10 = i12;
                        }
                        iArr4[s8] = abstractC0283bUUU4.kj(iBj3 - (s9 ^ i10));
                        s8 = (s8 & 1) + (s8 | 1);
                    }
                    if (!str.equals(new String(iArr4, 0, s8))) {
                        return false;
                    }
                    if (PermissionHelper.hasPermission(this, str3)) {
                        pickContactAsync();
                    } else {
                        getReadPermission(3);
                    }
                } else if (PermissionHelper.hasPermission(this, str4)) {
                    remove(this.executeArgs);
                } else {
                    getWritePermission(2);
                }
            } else if (PermissionHelper.hasPermission(this, str4)) {
                save(this.executeArgs);
            } else {
                getWritePermission(1);
            }
        } else if (PermissionHelper.hasPermission(this, str3)) {
            search(this.executeArgs);
        } else {
            getReadPermission(0);
        }
        return true;
    }

    protected void getReadPermission(int i) {
        int iUU = ZK.UU();
        short s = (short) ((iUU | 22249) & ((~iUU) | (~22249)));
        int[] iArr = new int["#1(750,v:0>:7BC:AA\u0002'\u001b\u0018\u001c8\u001d**1\u001f\"44".length()];
        Xr xr = new Xr("#1(750,v:0>:7BC:AA\u0002'\u001b\u0018\u001c8\u001d**1\u001f\"44");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            iArr[i2] = abstractC0283bUUU.kj(abstractC0283bUUU.bj(iHm) - ((s & i2) + (s | i2)));
            i2++;
        }
        PermissionHelper.requestPermission(this, i, new String(iArr, 0, i2));
    }

    protected void getWritePermission(int i) {
        int iUU = Bf.UU();
        short s = (short) ((iUU | (-16090)) & ((~iUU) | (~(-16090))));
        short sUU = (short) (Bf.UU() ^ (-29143));
        int[] iArr = new int["q\u007fv\u0006\u0004~zE\t~\r\t\u0006\u0011\u0012\t\u0010\u0010Pzvnzl\blyy\u0001nq\u0004\u0004".length()];
        Xr xr = new Xr("q\u007fv\u0006\u0004~zE\t~\r\t\u0006\u0011\u0012\t\u0010\u0010Pzvnzl\blyy\u0001nq\u0004\u0004");
        int i2 = 0;
        while (xr.zm()) {
            int iHm = xr.hm();
            AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
            int iBj = abstractC0283bUUU.bj(iHm);
            short s2 = s;
            int i3 = i2;
            while (i3 != 0) {
                int i4 = s2 ^ i3;
                i3 = (s2 & i3) << 1;
                s2 = i4 == true ? 1 : 0;
            }
            iArr[i2] = abstractC0283bUUU.kj((iBj - s2) + sUU);
            i2 = (i2 & 1) + (i2 | 1);
        }
        PermissionHelper.requestPermission(this, i, new String(iArr, 0, i2));
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1000) {
            if (i2 == -1) {
                String lastPathSegment = intent.getData().getLastPathSegment();
                ContentResolver contentResolver = this.f221cordova.getActivity().getContentResolver();
                Uri uri = ContactsContract.RawContacts.CONTENT_URI;
                short sUU = (short) (GZ.UU() ^ 19981);
                int iUU = GZ.UU();
                String strJU = TL.JU("P;\t", sUU, (short) (((~6926) & iUU) | ((~iUU) & 6926)));
                String[] strArr = {strJU};
                int iUU2 = Bf.UU();
                short s = (short) (((~(-3783)) & iUU2) | ((~iUU2) & (-3783)));
                int[] iArr = new int["2ebHM+XZ2xc\u0019,".length()];
                Xr xr = new Xr("2ebHM+XZ2xc\u0019,");
                short s2 = 0;
                while (xr.zm()) {
                    int iHm = xr.hm();
                    AbstractC0283bU abstractC0283bUUU = AbstractC0283bU.UU(iHm);
                    int iBj = abstractC0283bUUU.bj(iHm);
                    short s3 = C0495yd.UU[s2 % C0495yd.UU.length];
                    int i3 = s + s2;
                    iArr[s2] = abstractC0283bUUU.kj(iBj - ((s3 | i3) & ((~s3) | (~i3))));
                    int i4 = 1;
                    while (i4 != 0) {
                        int i5 = s2 ^ i4;
                        i4 = (s2 & i4) << 1;
                        s2 = i5 == true ? 1 : 0;
                    }
                }
                Cursor cursorQuery = contentResolver.query(uri, strArr, new String(iArr, 0, s2) + lastPathSegment, null, null);
                if (!cursorQuery.moveToFirst()) {
                    CallbackContext callbackContext = this.callbackContext;
                    int iUU3 = GZ.UU();
                    callbackContext.error(ServiceConnectionC0361kT.gU("\t5402^- \u001f0,\u001e\u001cV-\u001d\u001d\u001f\u0017P\"\u0014\"\u001f\u0015\u0010 \u0012\u0016\u000eE\b\u0013\u0011\u0016\u0002\u0003\u0013=\u000f|\u00129\u0002{", (short) (((~18813) & iUU3) | ((~iUU3) & 18813))));
                    return;
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndex(strJU));
                cursorQuery.close();
                try {
                    this.callbackContext.success(this.contactAccessor.getContactById(string));
                    return;
                } catch (JSONException e) {
                    int iUU4 = ZK.UU();
                    short s4 = (short) ((iUU4 | 4535) & ((~iUU4) | (~4535)));
                    int[] iArr2 = new int[")TRWCDT~/RAMS".length()];
                    Xr xr2 = new Xr(")TRWCDT~/RAMS");
                    short s5 = 0;
                    while (xr2.zm()) {
                        int iHm2 = xr2.hm();
                        AbstractC0283bU abstractC0283bUUU2 = AbstractC0283bU.UU(iHm2);
                        int iBj2 = abstractC0283bUUU2.bj(iHm2);
                        short s6 = s4;
                        int i6 = s4;
                        while (i6 != 0) {
                            int i7 = s6 ^ i6;
                            i6 = (s6 & i6) << 1;
                            s6 = i7 == true ? 1 : 0;
                        }
                        int i8 = s6 + s5;
                        while (iBj2 != 0) {
                            int i9 = i8 ^ iBj2;
                            iBj2 = (i8 & iBj2) << 1;
                            i8 = i9;
                        }
                        iArr2[s5] = abstractC0283bUUU2.kj(i8);
                        int i10 = 1;
                        while (i10 != 0) {
                            int i11 = s5 ^ i10;
                            i10 = (s5 & i10) << 1;
                            s5 = i11 == true ? 1 : 0;
                        }
                    }
                    String str = new String(iArr2, 0, s5);
                    int iUU5 = qd.UU();
                    LOG.e(str, C0300eb.QU("3;:8\rRPWM\u000e", (short) (((~(-8341)) & iUU5) | ((~iUU5) & (-8341)))), e);
                }
            } else if (i2 == 0) {
                this.callbackContext.error(6);
                return;
            }
            this.callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, 0));
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRequestPermissionResult(int i, String[] strArr, int[] iArr) throws JSONException {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2 = (i2 & 1) + (i2 | 1)) {
            if (iArr[i2] == -1) {
                this.callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, 20));
                return;
            }
        }
        if (i == 0) {
            search(this.executeArgs);
            return;
        }
        if (i == 1) {
            save(this.executeArgs);
        } else if (i == 2) {
            remove(this.executeArgs);
        } else {
            if (i != 3) {
                return;
            }
            pickContactAsync();
        }
    }

    @Override // org.apache.cordova.CordovaPlugin
    public void onRestoreStateForActivityResult(Bundle bundle, CallbackContext callbackContext) {
        this.callbackContext = callbackContext;
        this.contactAccessor = new ContactAccessorSdk5(this.f221cordova);
    }
}
