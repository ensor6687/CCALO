package com.twca.twid.view;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.twca.twid.client.TwidBrowserClient;
import com.twca.twid.client.g;
import com.twca.twid.util.h;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a extends AlertDialog {
    public static final Logger i = LoggerFactory.getLogger((Class<?>) a.class);

    /* renamed from: a, reason: collision with root package name */
    public List<String> f205a;
    public ListView b;
    public d c;
    public boolean d;
    public e e;
    public final int f;
    public final int g;
    public final int h;

    /* renamed from: com.twca.twid.view.a$a, reason: collision with other inner class name */
    public class DialogInterfaceOnClickListenerC0050a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC0050a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            a aVar = a.this;
            if (aVar.d) {
                return;
            }
            if (aVar.c.b >= 0) {
                aVar.d = true;
                aVar.dismiss();
                if (a.this.e == null || i != -2) {
                    return;
                }
                TwidBrowserClient.u.info("DeployDelegate: cancel select browser");
                return;
            }
            if (i == -1) {
                Context context = aVar.getContext();
                a aVar2 = a.this;
                int i2 = aVar2.g;
                int i3 = aVar2.h;
                int i4 = h.f199a;
                h.a(context, context.getString(i2), context.getString(i3), null);
            }
        }
    }

    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            a aVar = a.this;
            if (aVar.d) {
                return;
            }
            aVar.d = true;
            if (aVar.e != null) {
                TwidBrowserClient.u.info("DeployDelegate: cancel select browser");
            }
        }
    }

    public class c implements AdapterView.OnItemClickListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            a aVar = a.this;
            aVar.c.b = i;
            aVar.d = true;
            aVar.dismiss();
            a aVar2 = a.this;
            e eVar = aVar2.e;
            if (eVar != null) {
                String str = aVar2.f205a.get(i);
                g gVar = (g) eVar;
                TwidBrowserClient.u.info("DeployDelegate: browser selected: {}", str);
                TwidBrowserClient.a(gVar.b, gVar.f136a, str, false);
            }
        }
    }

    public static class d extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final Context f209a;
        public int b = -1;
        public final List<Drawable> c;
        public final List<String> d;
        public final int e;

        /* renamed from: com.twca.twid.view.a$d$a, reason: collision with other inner class name */
        public static class C0051a {

            /* renamed from: a, reason: collision with root package name */
            public ImageView f210a;
            public TextView b;
        }

        public d(Context context, ArrayList arrayList, ArrayList arrayList2, int i) {
            if (arrayList.size() != arrayList2.size()) {
                throw new IllegalArgumentException("icon and text list size do not match");
            }
            this.f209a = context;
            this.c = arrayList;
            this.d = arrayList2;
            this.e = i;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.d.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            if (i < 0 || i >= this.d.size()) {
                return null;
            }
            return this.d.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            C0051a c0051a;
            if (view == null) {
                view = LayoutInflater.from(this.f209a).inflate(this.e, viewGroup, false);
                c0051a = new C0051a();
                c0051a.f210a = (ImageView) view.findViewById(R.id.icon);
                c0051a.b = (TextView) view.findViewById(R.id.text1);
                view.setTag(c0051a);
            } else {
                c0051a = (C0051a) view.getTag();
            }
            c0051a.f210a.setImageDrawable(this.c.get(i));
            c0051a.b.setText(this.d.get(i));
            return view;
        }
    }

    public interface e {
    }

    public a() {
        throw null;
    }

    public a(Context context, List<String> list, int i2, int i3, int i4) throws PackageManager.NameNotFoundException {
        super(context);
        this.g = i2;
        this.h = i3;
        this.f = i4;
        this.f205a = list;
        a();
    }

    public static Drawable a(Context context, PackageInfo packageInfo) {
        try {
            Drawable drawableForDensity = context.createPackageContext(packageInfo.packageName, 2).getResources().getDrawableForDensity(packageInfo.applicationInfo.icon, 640, null);
            return drawableForDensity == null ? packageInfo.applicationInfo.loadIcon(context.getPackageManager()) : drawableForDensity;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new AssertionError(e2);
        }
    }

    public final void a() throws PackageManager.NameNotFoundException {
        setCanceledOnTouchOutside(false);
        setTitle(this.g);
        setButton(-2, getContext().getString(com.twca.twid.core.R.string.twid_btn_cancel), new DialogInterfaceOnClickListenerC0050a());
        setOnDismissListener(new b());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        PackageManager packageManager = getContext().getPackageManager();
        for (String str : this.f205a) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                if (packageInfo.packageName.equals(str)) {
                    i.debug("loadPackageInfo: found installed {}", str);
                    arrayList2.add(packageInfo.applicationInfo.loadLabel(packageManager).toString());
                    arrayList.add(a(getContext(), packageInfo));
                    arrayList3.add(str);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.f205a = arrayList3;
        ListView listView = (ListView) LayoutInflater.from(getContext()).inflate(com.twca.twid.core.R.layout.twid_dialog_custom_cert_chooser, (ViewGroup) null);
        this.b = listView;
        setView(listView);
        if (this.c == null) {
            this.c = new d(getContext(), arrayList, arrayList2, this.f);
        }
        this.b.setAdapter((ListAdapter) this.c);
        this.b.setOnItemClickListener(new c());
    }
}
