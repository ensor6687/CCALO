package com.twca.twid.view;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.twca.android.task.d;
import com.twca.twid.client.m;
import com.twca.twid.core.R;
import com.twca.twid.util.h;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b extends AlertDialog {

    /* renamed from: a, reason: collision with root package name */
    public ListView f211a;
    public e b;
    public boolean c;
    public f d;
    public final int e;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            b bVar = b.this;
            if (bVar.c) {
                return;
            }
            int i2 = bVar.b.d;
            if (i2 < 0) {
                if (i == -1) {
                    Context context = bVar.getContext();
                    int i3 = R.string.twid_alert_title_info;
                    int i4 = R.string.twid_msg_signer_not_selected;
                    int i5 = h.f199a;
                    h.a(context, context.getString(i3), context.getString(i4), null);
                    return;
                }
                return;
            }
            bVar.c = true;
            bVar.dismiss();
            b bVar2 = b.this;
            f fVar = bVar2.d;
            if (fVar != null) {
                if (i == -2) {
                    ((d.b.a) ((m) fVar).f144a).a(null);
                } else if (i == -1 && bVar2.b != null) {
                    ((d.b.a) ((m) fVar).f144a).a(Integer.valueOf(i2));
                }
            }
        }
    }

    /* renamed from: com.twca.twid.view.b$b, reason: collision with other inner class name */
    public class DialogInterfaceOnShowListenerC0052b implements DialogInterface.OnShowListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DialogInterface.OnClickListener f213a;

        /* renamed from: com.twca.twid.view.b$b$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogInterfaceOnShowListenerC0052b dialogInterfaceOnShowListenerC0052b = DialogInterfaceOnShowListenerC0052b.this;
                dialogInterfaceOnShowListenerC0052b.f213a.onClick(b.this, -1);
            }
        }

        public DialogInterfaceOnShowListenerC0052b(a aVar) {
            this.f213a = aVar;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            b.this.getButton(-1).setOnClickListener(new a());
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            b bVar = b.this;
            if (bVar.c) {
                return;
            }
            bVar.c = true;
            f fVar = bVar.d;
            if (fVar != null) {
                ((d.b.a) ((m) fVar).f144a).a(null);
            }
        }
    }

    public class d implements AdapterView.OnItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DialogInterface.OnClickListener f216a;

        public d(a aVar) {
            this.f216a = aVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            b bVar = b.this;
            bVar.b.d = i;
            this.f216a.onClick(bVar, -1);
        }
    }

    public static class e extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final Context f217a;
        public final List<? extends com.twca.twid.data.entity.h> b;
        public final int c = R.layout.twid_list_item_twid_detail_selectable;
        public int d;

        public e(Context context, List<? extends com.twca.twid.data.entity.h> list) {
            this.d = -1;
            this.f217a = context;
            this.b = list;
            if (list.size() == 1) {
                this.d = 0;
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            if (i < 0 || i >= this.b.size()) {
                return null;
            }
            return this.b.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return ((com.twca.twid.data.entity.h) getItem(i)).getId();
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            com.twca.twid.view.c cVar;
            if (view == null) {
                view = LayoutInflater.from(this.f217a).inflate(this.c, viewGroup, false);
                cVar = new com.twca.twid.view.c(view);
            } else {
                cVar = (com.twca.twid.view.c) view.getTag();
            }
            cVar.a(this.b.get(i));
            return view;
        }
    }

    public interface f {
    }

    public b(Context context, List<? extends com.twca.twid.data.entity.h> list) {
        super(context);
        this.e = R.string.twid_title_dialog_cert_chooser;
        a(list);
    }

    public final void a(List<? extends com.twca.twid.data.entity.h> list) {
        setCanceledOnTouchOutside(false);
        setTitle(this.e);
        a aVar = new a();
        setButton(-1, getContext().getString(R.string.twid_btn_confirm), (DialogInterface.OnClickListener) null);
        setOnShowListener(new DialogInterfaceOnShowListenerC0052b(aVar));
        setButton(-2, getContext().getString(R.string.twid_btn_cancel), aVar);
        setOnDismissListener(new c());
        ListView listView = (ListView) LayoutInflater.from(getContext()).inflate(R.layout.twid_dialog_custom_cert_chooser, (ViewGroup) null);
        this.f211a = listView;
        setView(listView);
        if (this.b == null) {
            this.b = new e(getContext(), list);
        }
        this.f211a.setAdapter((ListAdapter) this.b);
        this.f211a.setOnItemClickListener(new d(aVar));
    }
}
