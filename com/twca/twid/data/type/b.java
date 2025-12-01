package com.twca.twid.data.type;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f191a;
    public final int b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final b f192a = new b(-1, -1);
        public static final b b = new b(0, Integer.MAX_VALUE);
    }

    public b(int i, int i2) {
        this.f191a = i;
        this.b = i2;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("")) {
            return a.f192a;
        }
        if (str.equals("*")) {
            return a.b;
        }
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length != 1) {
            return new b(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue());
        }
        int iIntValue = Integer.valueOf(strArrSplit[0]).intValue();
        return new b(iIntValue, iIntValue);
    }

    public final String toString() {
        return this == a.f192a ? "" : this == a.b ? "*" : this.f191a + "," + this.b;
    }
}
