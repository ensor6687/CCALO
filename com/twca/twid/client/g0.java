package com.twca.twid.client;

import android.content.Context;
import com.twca.twid.core.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class g0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f137a;
    public final String b;
    public final String c;
    public final String d;
    public final HashMap e = new HashMap();

    @Inject
    public g0(Context context) {
        this.f137a = context.getString(R.string.twid_text_twid_detail_title_twidcert);
        this.b = context.getString(R.string.twid_text_twid_detail_issuer_twidcert);
        this.c = context.getString(R.string.twid_text_twid_detail_ra_twidcert);
        this.d = context.getString(R.string.twid_text_twid_detail_title_mywebcert);
    }

    @Override // com.twca.twid.client.f0
    public final com.twca.twid.data.entity.h a(long j) {
        return (com.twca.twid.data.entity.h) this.e.get(Long.valueOf(j));
    }

    @Override // com.twca.twid.client.f0
    public final ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            com.twca.twid.data.entity.b bVar = (com.twca.twid.data.entity.b) it2.next();
            if (bVar instanceof com.twca.twid.data.entity.g) {
                bVar.l = this.f137a;
                com.twca.twid.data.entity.g gVar = (com.twca.twid.data.entity.g) bVar;
                gVar.m = this.b;
                gVar.n = this.c;
            } else if (bVar instanceof com.twca.twid.data.entity.d) {
                bVar.l = this.d;
            }
            this.e.put(Long.valueOf(bVar.f184a), bVar);
            arrayList.add(bVar);
        }
        return arrayList;
    }
}
