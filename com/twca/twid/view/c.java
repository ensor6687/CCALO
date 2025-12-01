package com.twca.twid.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.twca.twid.core.R;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final View f218a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;

    public c(View view) {
        this.f218a = view;
        this.b = (ImageView) view.findViewById(R.id.twid_list_twid_detail_icon);
        this.c = (TextView) view.findViewById(R.id.twid_list_twid_detail_text);
        this.d = (TextView) view.findViewById(R.id.twid_list_twid_detail_text_issuer);
        this.e = (TextView) view.findViewById(R.id.twid_list_twid_detail_text_cn);
        this.f = (TextView) view.findViewById(R.id.twid_list_twid_detail_text_ntb);
        this.g = (TextView) view.findViewById(R.id.twid_list_twid_detail_text_nta);
        this.h = (TextView) view.findViewById(R.id.twid_list_twid_detail_text_cert_class);
        view.setTag(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.twca.twid.data.entity.h r8) {
        /*
            r7 = this;
            android.widget.ImageView r1 = r7.b
            int r0 = r8.a()
            int r0 = com.twca.android.concurrent.b.a(r0)
            r1.setImageLevel(r0)
            android.widget.TextView r1 = r7.c
            java.lang.String r0 = r8.b()
            r1.setText(r0)
            android.widget.TextView r1 = r7.d
            java.lang.String r0 = r8.h()
            r1.setText(r0)
            java.lang.String r0 = r8.e()
            if (r0 == 0) goto L44
            java.lang.String r0 = r8.e()
            int r0 = r0.length()
            r5 = 10
            if (r0 < r5) goto L44
            java.lang.String r0 = r8.e()
            r6 = 0
            java.lang.String r2 = r0.substring(r6, r5)
            int r0 = com.twca.twid.util.l.f203a
            if (r2 == 0) goto L44
            int r0 = r2.length()
            if (r0 == r5) goto L89
        L44:
            android.widget.TextView r3 = r7.e
            java.lang.String r0 = r8.e()
        L4a:
            r3.setText(r0)
            android.widget.TextView r2 = r7.f
            android.view.View r0 = r7.f218a
            r0.getContext()
            java.util.Date r1 = r8.g()
            int r0 = com.twca.twid.util.l.f203a
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r3 = "yyyy年MM月dd日"
            r0.<init>(r3)
            java.lang.String r0 = r0.format(r1)
            r2.setText(r0)
            android.widget.TextView r2 = r7.g
            android.view.View r0 = r7.f218a
            r0.getContext()
            java.util.Date r1 = r8.f()
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            r0.<init>(r3)
            java.lang.String r0 = r0.format(r1)
            r2.setText(r0)
            android.widget.TextView r1 = r7.h
            java.lang.String r0 = r8.d()
            r1.setText(r0)
            return
        L89:
            java.lang.String r0 = "[a-zA-Z][0-9]{9}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.util.regex.Matcher r1 = r0.matcher(r2)
            boolean r0 = r1.find()
            if (r0 == 0) goto L44
            int r0 = r1.start()
            if (r0 != 0) goto L44
            int r1 = r1.end()
            int r0 = r2.length()
            if (r1 != r0) goto L44
            android.widget.TextView r3 = r7.e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = r8.e()
            java.lang.String r0 = r0.substring(r6, r5)
            if (r0 == 0) goto Lcc
            char[] r2 = r0.toCharArray()
            r1 = 4
        Lbf:
            r0 = 6
            if (r1 > r0) goto Lce
            int r0 = r2.length
            if (r1 >= r0) goto Lce
            r0 = 42
            r2[r1] = r0
            int r1 = r1 + 1
            goto Lbf
        Lcc:
            r0 = 0
            goto Ld3
        Lce:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
        Ld3:
            java.lang.StringBuilder r2 = r4.append(r0)
            java.lang.String r1 = r8.e()
            java.lang.String r0 = r8.e()
            int r0 = r0.length()
            java.lang.String r0 = r1.substring(r5, r0)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twca.twid.view.c.a(com.twca.twid.data.entity.h):void");
    }
}
