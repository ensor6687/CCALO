package com.twca.twid.cert;

import java.util.Comparator;
import java.util.Date;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class j implements Comparator<com.twca.twid.data.entity.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f90a;
    public final /* synthetic */ boolean b;

    public j(boolean z, boolean z2) {
        this.f90a = z;
        this.b = z2;
    }

    @Override // java.util.Comparator
    public final int compare(com.twca.twid.data.entity.b bVar, com.twca.twid.data.entity.b bVar2) {
        Date date;
        Date date2;
        com.twca.twid.data.entity.b bVar3 = bVar;
        com.twca.twid.data.entity.b bVar4 = bVar2;
        int i = -bVar3.j.compareTo(bVar4.j);
        if (i != 0) {
            return i;
        }
        if (this.f90a) {
            date = bVar3.h;
            date2 = bVar4.h;
        } else {
            date = bVar3.g;
            date2 = bVar4.g;
        }
        int iCompareTo = date.compareTo(date2);
        return !this.b ? -iCompareTo : iCompareTo;
    }
}
