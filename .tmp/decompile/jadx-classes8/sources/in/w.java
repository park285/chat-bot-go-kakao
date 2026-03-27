package in;

import EU.C;
import IZ.H1;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.bubble.plusleverage.model.component.PlusOption;
import com.kakao.talk.db.model.Friend;
import eA.M;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlusOptionItemLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002;9B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u001b\u00101\u001a\u00020\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\r2\u0006\u00103\u001a\u00020,H\u0002¢\u0006\u0004\b4\u00105J\u0013\u00107\u001a\u00020\r*\u000206H\u0002¢\u0006\u0004\b7\u00108R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u0002060@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:R\u0018\u0010C\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010BR\u0014\u0010\u0003\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010H¨\u0006J"}, d2 = {"Lin/w;", "", "", "optionLayout", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;", "optionItemList", "", "answer", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "", "id", "", "h", "(Ljava/lang/Long;)V", "pfId", "serviceId", "pollId", "sendId", "m", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "layout", "d", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V", "Landroid/content/Context;", "context", "p", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "Lkotlin/Function1;", "onClick", "i", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View$OnLongClickListener;", "onLongClick", "k", "(Landroid/view/View$OnLongClickListener;)V", "index", "g", "(I)V", "selectedIndex", "", "isActive", "o", "(Ljava/lang/Integer;Z)V", "participationRate", "q", "(Ljava/util/List;)V", "clickable", "n", "(Z)V", "Lin/s;", "e", "(Lin/s;)V", "a", "Ljava/util/List;", "b", "I", "c", "Ljava/lang/Long;", "chatLogId", "", "optionButtonList", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "Lin/w$a;", "f", "Lin/w$a;", "Lin/w$b;", "Lin/w$b;", "trackInfo", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<PlusOption> optionItemList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int answer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Long chatLogId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<s> optionButtonList = new ArrayList();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public View.OnLongClickListener onLongClickListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final a optionLayout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public TrackInfo trackInfo;

    /* JADX INFO: compiled from: PlusOptionItemLayout.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \t2\u00020\u0001:\u0003\u0010\u0011\tJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lin/w$a;", "", "Landroid/content/Context;", "context", "", "index", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;", "plusOption", "Lin/s;", "a", "(Landroid/content/Context;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;)Lin/s;", "getColumnCount", "()I", "columnCount", "getPaddingTop", "paddingTop", "b", "c", "Lin/w$a$b;", "Lin/w$a$c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.a;

        /* JADX INFO: renamed from: in.w$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: PlusOptionItemLayout.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/w$a$a;", "", "<init>", "()V", "", "layout", "Lin/w$a;", "a", "(Ljava/lang/String;)Lin/w$a;", "", "b", "(Ljava/lang/String;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public static final /* synthetic */ Companion a = new Companion();

            public final a a(String layout) {
                String lowerCase;
                if (layout != null) {
                    lowerCase = layout.toLowerCase(Locale.ROOT);
                    Intrinsics.i(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                return Intrinsics.e(lowerCase, "tile") ? c.b : b.b;
            }

            public final boolean b(String layout) {
                String lowerCase;
                Object obj = null;
                if (layout != null) {
                    lowerCase = layout.toLowerCase(Locale.ROOT);
                    Intrinsics.i(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.e(lowerCase, "tile")) {
                    obj = c.b;
                } else if (Intrinsics.e(lowerCase, "list")) {
                    obj = b.b;
                }
                return obj != null;
            }
        }

        /* JADX INFO: compiled from: PlusOptionItemLayout.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\u001d\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0011¨\u0006\u001e"}, d2 = {"Lin/w$a$b;", "Lin/w$a;", "<init>", "()V", "Landroid/content/Context;", "context", "", "index", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;", "plusOption", "Lin/s;", "a", "(Landroid/content/Context;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;)Lin/s;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "I", "getColumnCount", "columnCount", "d", "getPaddingTop", "paddingTop", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final /* data */ class b implements a {
            public static final b b = new b();

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public static final int columnCount = 1;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public static final int paddingTop = (int) (11 * Resources.getSystem().getDisplayMetrics().density);

            /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, androidx.constraintlayout.widget.ConstraintLayout, in.s, in.x] */
            @Override // in.w.a
            public s a(Context context, int index, PlusOption plusOption) {
                Intrinsics.j(context, "context");
                Intrinsics.j(plusOption, "plusOption");
                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -2;
                ?? xVar = new x(context, null, 0, 6, null);
                xVar.setNumberingIcon(index);
                String strB = plusOption.b();
                if (strB == null) {
                    strB = "";
                }
                xVar.setText(strB);
                xVar.E(xVar.getResources().getColor(2131100193, null), 1.0f);
                xVar.setCornerRadius(37 * Resources.getSystem().getDisplayMetrics().density);
                xVar.setLayoutParams(layoutParams);
                s50.h.k((View) xVar, (Integer) null, (Integer) null, (Integer) null, Integer.valueOf((int) (11 * Resources.getSystem().getDisplayMetrics().density)), 7, (Object) null);
                xVar.setMinHeight((int) (42 * Resources.getSystem().getDisplayMetrics().density));
                return xVar;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            @Override // in.w.a
            public int getColumnCount() {
                return columnCount;
            }

            @Override // in.w.a
            public int getPaddingTop() {
                return paddingTop;
            }

            public int hashCode() {
                return -2141926626;
            }

            public String toString() {
                return "List";
            }
        }

        /* JADX INFO: compiled from: PlusOptionItemLayout.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u001a\u0010\u001d\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0011¨\u0006\u001e"}, d2 = {"Lin/w$a$c;", "Lin/w$a;", "<init>", "()V", "Landroid/content/Context;", "context", "", "index", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;", "plusOption", "Lin/s;", "a", "(Landroid/content/Context;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;)Lin/s;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "I", "getColumnCount", "columnCount", "d", "getPaddingTop", "paddingTop", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final /* data */ class c implements a {
            public static final c b = new c();

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public static final int columnCount = 2;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public static final int paddingTop = 0;

            /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View, in.n, in.s] */
            @Override // in.w.a
            public s a(Context context, int index, PlusOption plusOption) {
                Intrinsics.j(context, "context");
                Intrinsics.j(plusOption, "plusOption");
                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                layoutParams.width = 0;
                layoutParams.height = -2;
                layoutParams.columnSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
                layoutParams.rowSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
                if (index % 2 == 0) {
                    layoutParams.setMarginEnd((int) (3 * Resources.getSystem().getDisplayMetrics().density));
                } else {
                    layoutParams.setMarginStart((int) (3 * Resources.getSystem().getDisplayMetrics().density));
                }
                ?? nVar = new n(context, null, 0, 6, null);
                nVar.setNumberingIcon(index);
                String strB = plusOption.b();
                if (strB == null) {
                    strB = "";
                }
                nVar.setText(strB);
                nVar.E(nVar.getResources().getColor(2131100193, null), 1.0f);
                nVar.setCornerRadius(6 * Resources.getSystem().getDisplayMetrics().density);
                nVar.setLayoutParams(layoutParams);
                s50.h.k((View) nVar, (Integer) null, (Integer) null, (Integer) null, Integer.valueOf((int) (11 * Resources.getSystem().getDisplayMetrics().density)), 7, (Object) null);
                nVar.W(plusOption.getThumbnail());
                return nVar;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            @Override // in.w.a
            public int getColumnCount() {
                return columnCount;
            }

            @Override // in.w.a
            public int getPaddingTop() {
                return paddingTop;
            }

            public int hashCode() {
                return -2141688530;
            }

            public String toString() {
                return "Tile";
            }
        }

        s a(Context context, int index, PlusOption plusOption);

        int getColumnCount();

        int getPaddingTop();
    }

    public w(String str, List<PlusOption> list, int i) {
        this.optionItemList = list;
        this.answer = i;
        this.optionLayout = a.INSTANCE.a(str);
    }

    public static final void f(w wVar, View view) {
        wVar.n(false);
    }

    public static final Unit j(Function1 function1, int i, w wVar, View view) {
        Intrinsics.j(view, "it");
        function1.invoke(Integer.valueOf(i));
        wVar.n(true);
        return Unit.a;
    }

    public static final boolean l(w wVar, View view) {
        View.OnLongClickListener onLongClickListener = wVar.onLongClickListener;
        if (onLongClickListener == null) {
            return true;
        }
        onLongClickListener.onLongClick(view);
        return true;
    }

    public final void d(LayoutInflater inflater, ViewGroup layout) {
        Intrinsics.j(inflater, "inflater");
        Intrinsics.j(layout, "layout");
        View viewInflate = inflater.inflate(2131559967, layout, false);
        Intrinsics.g(viewInflate);
        float f = 11;
        s50.h.k(viewInflate, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * f)), Integer.valueOf((int) (f * Resources.getSystem().getDisplayMetrics().density)), (Integer) null, (Integer) null, 12, (Object) null);
        GridLayout gridLayout = (GridLayout) viewInflate;
        gridLayout.setColumnCount(this.optionLayout.getColumnCount());
        gridLayout.setOrientation(0);
        gridLayout.setPadding(0, this.optionLayout.getPaddingTop(), 0, 0);
        layout.addView(viewInflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(s sVar) {
        sVar.setOnClickListener(new View.OnClickListener() { // from class: in.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.f(this.C, view);
            }
        });
        sVar.setOnLongClickListener(this.onLongClickListener);
    }

    public final void g(int index) {
        Tp.a.a.b(index == this.answer ? new M(1, this.chatLogId) : new M(2, this.chatLogId));
    }

    public final void h(Long id) {
        this.chatLogId = id;
    }

    public final void i(final Function1<? super Integer, Unit> onClick) {
        Intrinsics.j(onClick, "onClick");
        final int i = 0;
        for (Object obj : this.optionButtonList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            s50.h.m((s) obj, 0L, new Function1() { // from class: in.v
                public final Object invoke(Object obj2) {
                    return w.j(onClick, i, this, (View) obj2);
                }
            }, 1, (Object) null);
            i = i2;
        }
    }

    public final void k(View.OnLongClickListener onLongClick) {
        this.onLongClickListener = onLongClick;
        Iterator<T> it = this.optionButtonList.iterator();
        while (it.hasNext()) {
            ((s) it.next()).setOnLongClickListener(new View.OnLongClickListener() { // from class: in.t
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return w.l(this.C, view);
                }
            });
        }
    }

    public final void m(long pfId, String serviceId, String pollId, String sendId) {
        Intrinsics.j(serviceId, "serviceId");
        Intrinsics.j(pollId, "pollId");
        Intrinsics.j(sendId, "sendId");
        this.trackInfo = new TrackInfo(pfId, serviceId, pollId, sendId, false, false, 48, null);
    }

    public final void n(boolean clickable) {
        TrackInfo trackInfo = this.trackInfo;
        if (trackInfo != null) {
            Friend friendG = H1.a.G(trackInfo.getPfId());
            C.g.a.j(trackInfo.getPfId(), trackInfo.getServiceId(), trackInfo.getPollId(), trackInfo.getSendId(), trackInfo.getIsActive(), trackInfo.getIsParticipated(), friendG != null ? Boolean.valueOf(friendG.M0()) : null, clickable);
        }
    }

    public final void o(Integer selectedIndex, boolean isActive) {
        TrackInfo trackInfo = this.trackInfo;
        if (trackInfo != null) {
            trackInfo.h(selectedIndex != null);
            trackInfo.g(isActive);
        }
        boolean z = isActive && selectedIndex == null;
        int i = 0;
        for (Object obj : this.optionButtonList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            s sVar = (s) obj;
            if (!z) {
                e(sVar);
            }
            if (!isActive) {
                s.C(sVar, false, false, 2, null);
                xT.b bVar = xT.b.a;
                Long l = this.chatLogId;
                if (l == null) {
                    return;
                }
                bVar.i(l.longValue());
                if (i == this.answer) {
                    s.G(sVar, true, false, 2, null);
                }
                if (selectedIndex != null && selectedIndex.intValue() == i) {
                    s.J(sVar, true, false, 2, null);
                }
                sVar.R();
            } else if (selectedIndex != null) {
                if (i == selectedIndex.intValue() || i == this.answer) {
                    s.G(sVar, i == this.answer, false, 2, null);
                }
                s.J(sVar, selectedIndex.intValue() == i, false, 2, null);
                sVar.R();
            }
            i = i2;
        }
    }

    public final void p(Context context, ViewGroup layout) {
        Intrinsics.j(context, "context");
        Intrinsics.j(layout, "layout");
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131365007);
        viewGroup.removeAllViews();
        this.optionButtonList.clear();
        List<PlusOption> list = this.optionItemList;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ConstraintLayout constraintLayoutA = this.optionLayout.a(context, i, (PlusOption) obj);
                viewGroup.addView(constraintLayoutA);
                this.optionButtonList.add((s) constraintLayoutA);
                i = i2;
            }
        }
    }

    public final void q(List<Integer> participationRate) {
        Intrinsics.j(participationRate, "participationRate");
        int i = 0;
        for (Object obj : this.optionButtonList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            s sVar = (s) obj;
            xT.b bVar = xT.b.a;
            Long l = this.chatLogId;
            if (l == null) {
                return;
            }
            if (bVar.c(l.longValue())) {
                sVar.setAnimated(true);
            }
            Integer num = (Integer) CollectionsKt.getOrNull(participationRate, i);
            sVar.setParticipationRate(num != null ? num.intValue() : 0);
            i = i2;
        }
        xT.b bVar2 = xT.b.a;
        Long l2 = this.chatLogId;
        if (l2 != null) {
            bVar2.i(l2.longValue());
        }
    }

    /* JADX INFO: renamed from: in.w$b, reason: from toString */
    /* JADX INFO: compiled from: PlusOptionItemLayout.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u000eR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 ¨\u0006#"}, d2 = {"Lin/w$b;", "", "", "pfId", "", "serviceId", "pollId", "sendId", "", "isActive", "isParticipated", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Ljava/lang/String;", "d", "c", "e", "Z", "()Z", "g", "(Z)V", "f", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TrackInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long pfId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String serviceId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String pollId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String sendId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public boolean isActive;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public boolean isParticipated;

        public TrackInfo(long j, String str, String str2, String str3, boolean z, boolean z2) {
            Intrinsics.j(str, "serviceId");
            Intrinsics.j(str2, "pollId");
            Intrinsics.j(str3, "sendId");
            this.pfId = j;
            this.serviceId = str;
            this.pollId = str2;
            this.sendId = str3;
            this.isActive = z;
            this.isParticipated = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getPfId() {
            return this.pfId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPollId() {
            return this.pollId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSendId() {
            return this.sendId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getServiceId() {
            return this.serviceId;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsActive() {
            return this.isActive;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackInfo)) {
                return false;
            }
            TrackInfo trackInfo = (TrackInfo) other;
            return this.pfId == trackInfo.pfId && Intrinsics.e(this.serviceId, trackInfo.serviceId) && Intrinsics.e(this.pollId, trackInfo.pollId) && Intrinsics.e(this.sendId, trackInfo.sendId) && this.isActive == trackInfo.isActive && this.isParticipated == trackInfo.isParticipated;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsParticipated() {
            return this.isParticipated;
        }

        public final void g(boolean z) {
            this.isActive = z;
        }

        public final void h(boolean z) {
            this.isParticipated = z;
        }

        public int hashCode() {
            return (((((((((Long.hashCode(this.pfId) * 31) + this.serviceId.hashCode()) * 31) + this.pollId.hashCode()) * 31) + this.sendId.hashCode()) * 31) + Boolean.hashCode(this.isActive)) * 31) + Boolean.hashCode(this.isParticipated);
        }

        public String toString() {
            return "TrackInfo(pfId=" + this.pfId + ", serviceId=" + this.serviceId + ", pollId=" + this.pollId + ", sendId=" + this.sendId + ", isActive=" + this.isActive + ", isParticipated=" + this.isParticipated + ")";
        }

        public /* synthetic */ TrackInfo(long j, String str, String str2, String str3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, str2, str3, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2);
        }
    }
}
