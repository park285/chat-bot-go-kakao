package tn;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.module.webview.contract.WebViewModuleFacade;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ry0.C3093Z;
import sP.v;
import yM.t;
import zf.p1;

/* JADX INFO: compiled from: UniversalAdultCoverItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Ltn/b;", "Ltn/c;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Lkotlin/Function1;", "", "", "sendClickLog", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Landroid/view/View$OnLongClickListener;)V", "e", "()V", "Lkotlin/jvm/functions/Function1;", "", "f", "I", "c", "()I", "layoutResId", "Lzf/b;", "g", "Lzf/b;", "verifyState", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<String, Unit> sendClickLog;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int layoutResId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final zf.b verifyState;

    /* JADX INFO: compiled from: UniversalAdultCoverItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zf.b.values().length];
            try {
                iArr[zf.b.NEED_VERIFY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zf.b.NOT_ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Context context, ViewGroup viewGroup, Function1<? super String, Unit> function1, View.OnLongClickListener onLongClickListener) {
        super(context, viewGroup, onLongClickListener);
        Intrinsics.j(context, "context");
        Intrinsics.j(viewGroup, "container");
        this.sendClickLog = function1;
        this.layoutResId = 2131558855;
        this.verifyState = p1.a.H();
    }

    public static final void h(b bVar, View view) {
        com.kakao.talk.activity.chatroom.d dVarN1;
        mf.h hVarM3;
        int i = a.a[bVar.verifyState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            Function1<String, Unit> function1 = bVar.sendClickLog;
            if (function1 != null) {
                function1.invoke("CON");
            }
            com.kakao.talk.activity.a.a.u(bVar.getContext(), v.f.a.f());
            return;
        }
        Function1<String, Unit> function12 = bVar.sendClickLog;
        if (function12 != null) {
            function12.invoke("VER");
        }
        com.kakao.talk.activity.chatroom.e context = bVar.getContext();
        String strF = null;
        com.kakao.talk.activity.chatroom.e eVar = context instanceof com.kakao.talk.activity.chatroom.e ? context : null;
        if (eVar != null && (dVarN1 = eVar.N1()) != null && (hVarM3 = dVarN1.M3()) != null) {
            strF = hVarM3.f();
        }
        if (strF == null || StringsKt__StringsKt.z0(strF)) {
            C3093Z.g(2132019371, 0, bVar.getContext(), 0L, 10, null);
            return;
        }
        Context context2 = bVar.getContext();
        Intent intentB = WebViewModuleFacade.b.b(t.Q(), bVar.getContext(), (Uri) null, false, 6, (Object) null);
        intentB.putExtra("finish_on_login", true);
        intentB.setData(Uri.parse(strF));
        context2.startActivity(intentB);
    }

    @Override // tn.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getLayoutResId() {
        return this.layoutResId;
    }

    @Override // tn.c
    public void e() {
        ImageView imageView = (ImageView) d().findViewById(2131364416);
        TextView textView = (TextView) d().findViewById(2131365277);
        TextView textView2 = (TextView) d().findViewById(2131362514);
        LinearLayout linearLayout = (LinearLayout) d().findViewById(2131363941);
        Intrinsics.g(imageView);
        s50.h.o(imageView);
        Intrinsics.g(textView);
        s50.h.o(textView);
        Intrinsics.g(textView2);
        s50.h.o(textView2);
        Intrinsics.g(linearLayout);
        s50.h.e(linearLayout);
        int i = a.a[this.verifyState.ordinal()];
        if (i == 1) {
            imageView.setImageResource(2131232955);
            imageView.setImageResource(2131232955);
            imageView.setContentDescription(imageView.getContext().getString(2132024366));
            textView.setText(getContext().getString(2132018050));
            textView2.setText(textView2.getContext().getString(2132018049));
            textView2.setBackgroundResource(2131235511);
            textView2.setTextColor(D2.b.getColor(textView2.getContext(), 2131100206));
        } else if (i != 2) {
            s50.h.e(imageView);
            s50.h.e(textView);
            s50.h.e(textView2);
        } else {
            imageView.setImageResource(2131232956);
            imageView.setContentDescription(imageView.getContext().getString(2132024365));
            textView.setText(getContext().getString(2132018052));
            textView2.setText(textView2.getContext().getString(2132018051));
            textView2.setBackgroundResource(2131232167);
            textView2.setTextColor(D2.b.getColor(textView2.getContext(), 2131100113));
        }
        if (HU.f.a.d3() || HU.c.a.s()) {
            s50.h.e(textView2);
            s50.h.o(linearLayout);
        }
        P40.a.p(P40.a.a, textView2, (String) null, 2, (Object) null);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: tn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.h(this.C, view);
            }
        });
    }
}
