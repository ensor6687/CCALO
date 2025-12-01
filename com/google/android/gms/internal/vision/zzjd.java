package com.google.android.gms.internal.vision;

import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzacc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class zzjd {
    public static final zzjd zzabu;
    public static final zzjd zzabv;
    public static final zzjd zzabw;
    public static final zzjd zzabx;
    public static final zzjd zzaby;
    public static final zzjd zzabz;
    public static final zzjd zzaca;
    public static final zzjd zzacb;
    public static final zzjd zzacc;
    public static final zzjd zzacd;
    public static final zzjd zzace;
    public static final zzjd zzacf;
    public static final zzjd zzacg;
    public static final zzjd zzach;
    public static final zzjd zzaci;
    public static final zzjd zzacj;
    public static final zzjd zzack;
    public static final zzjd zzacl;
    private static final /* synthetic */ zzjd[] zzaco;
    private final zzji zzacm;
    private final int zzacn;

    static {
        zzjd zzjdVar = new zzjd("DOUBLE", 0, zzji.DOUBLE, 1);
        zzabu = zzjdVar;
        zzjd zzjdVar2 = new zzjd("FLOAT", 1, zzji.FLOAT, 5);
        zzabv = zzjdVar2;
        final int i = 2;
        zzjd zzjdVar3 = new zzjd("INT64", 2, zzji.LONG, 0);
        zzabw = zzjdVar3;
        final int i2 = 3;
        zzjd zzjdVar4 = new zzjd("UINT64", 3, zzji.LONG, 0);
        zzabx = zzjdVar4;
        zzjd zzjdVar5 = new zzjd("INT32", 4, zzji.INT, 0);
        zzaby = zzjdVar5;
        zzjd zzjdVar6 = new zzjd("FIXED64", 5, zzji.LONG, 1);
        zzabz = zzjdVar6;
        zzjd zzjdVar7 = new zzjd("FIXED32", 6, zzji.INT, 5);
        zzaca = zzjdVar7;
        zzjd zzjdVar8 = new zzjd("BOOL", 7, zzji.BOOLEAN, 0);
        zzacb = zzjdVar8;
        final zzji zzjiVar = zzji.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzjd zzjdVar9 = new zzjd(str, i3, zzjiVar, i) { // from class: com.google.android.gms.internal.vision.zzje
            {
                int i4 = 2;
                zzjc zzjcVar = null;
                int i5 = 8;
            }
        };
        zzacc = zzjdVar9;
        final zzji zzjiVar2 = zzji.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzjd zzjdVar10 = new zzjd(str2, i4, zzjiVar2, i2) { // from class: com.google.android.gms.internal.vision.zzjf
            {
                int i5 = 3;
                zzjc zzjcVar = null;
                int i6 = 9;
            }
        };
        zzacd = zzjdVar10;
        final zzji zzjiVar3 = zzji.MESSAGE;
        final String str3 = IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE;
        final int i5 = 10;
        zzjd zzjdVar11 = new zzjd(str3, i5, zzjiVar3, i) { // from class: com.google.android.gms.internal.vision.zzjg
            {
                int i6 = 2;
                zzjc zzjcVar = null;
                int i7 = 10;
            }
        };
        zzace = zzjdVar11;
        final zzji zzjiVar4 = zzji.BYTE_STRING;
        final String str4 = "BYTES";
        final int i6 = 11;
        zzjd zzjdVar12 = new zzjd(str4, i6, zzjiVar4, i) { // from class: com.google.android.gms.internal.vision.zzjh
            {
                int i7 = 2;
                zzjc zzjcVar = null;
                int i8 = 11;
            }
        };
        zzacf = zzjdVar12;
        zzjd zzjdVar13 = new zzjd("UINT32", 12, zzji.INT, 0);
        zzacg = zzjdVar13;
        zzjd zzjdVar14 = new zzjd("ENUM", 13, zzji.ENUM, 0);
        zzach = zzjdVar14;
        zzjd zzjdVar15 = new zzjd("SFIXED32", 14, zzji.INT, 5);
        zzaci = zzjdVar15;
        zzjd zzjdVar16 = new zzjd("SFIXED64", 15, zzji.LONG, 1);
        zzacj = zzjdVar16;
        zzjd zzjdVar17 = new zzjd("SINT32", 16, zzji.INT, 0);
        zzack = zzjdVar17;
        zzjd zzjdVar18 = new zzjd("SINT64", 17, zzji.LONG, 0);
        zzacl = zzjdVar18;
        zzaco = new zzjd[]{zzjdVar, zzjdVar2, zzjdVar3, zzjdVar4, zzjdVar5, zzjdVar6, zzjdVar7, zzjdVar8, zzjdVar9, zzjdVar10, zzjdVar11, zzjdVar12, zzjdVar13, zzjdVar14, zzjdVar15, zzjdVar16, zzjdVar17, zzjdVar18};
    }

    private zzjd(String str, int i, zzji zzjiVar, int i2) {
        this.zzacm = zzjiVar;
        this.zzacn = i2;
    }

    /* synthetic */ zzjd(String str, int i, zzji zzjiVar, int i2, zzjc zzjcVar) {
        this(str, i, zzjiVar, i2);
    }

    public static zzjd[] values() {
        return (zzjd[]) zzaco.clone();
    }

    public final zzji zzho() {
        return this.zzacm;
    }

    public final int zzhp() {
        return this.zzacn;
    }
}
