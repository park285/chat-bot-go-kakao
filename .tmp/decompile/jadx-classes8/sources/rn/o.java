package rn;

import IZ.a0;
import L00.Z0;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultButton;
import com.kakao.talk.bubble.sharp.model.SearchResultFooter;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.imagekiller.e;
import com.kakao.talk.imagekiller.f;
import com.kakao.talk.imagekiller.j;
import com.kakao.talk.util.ImageUtils;
import com.kakao.talk.widget.RoundedImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MusicSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lrn/o;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "footer", "Landroid/view/View;", "rootView", "j", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Landroid/view/View;)V", "LIZ/a0$d;", "", "V", "(Landroid/view/View;)LIZ/a0$d;", "blurredUrl", "Y", "(Landroid/view/View;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "url", "Z", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;)V", "X", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/kakao/talk/widget/RoundedImageView;", "m", "Lcom/kakao/talk/widget/RoundedImageView;", "background", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o extends t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RoundedImageView background;

    /* JADX INFO: compiled from: MusicSearchViewItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"rn/o$a", "LIZ/a0$b;", "", "b", "()Ljava/lang/Boolean;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends a0.b<Boolean> {
        public final /* synthetic */ String C;
        public final /* synthetic */ o D;

        public a(String str, o oVar) {
            this.C = str;
            this.D = oVar;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Bitmap bitmapA;
            Bitmap bitmapB = L00.m.b(this.C, "default");
            return (bitmapB == null || (bitmapA = ImageUtils.a(bitmapB, 30)) == null) ? Boolean.FALSE : Boolean.valueOf(L00.m.e(bitmapA, this.D.X(this.C), "default"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    public static final void W(o oVar, View view, String str) {
        if (str == null) {
            return;
        }
        String strX = oVar.X(str);
        if (Z0.q(com.kakao.talk.util.n.r(strX, "default"))) {
            oVar.Y(view, strX);
        } else {
            oVar.Z(oVar.getActivity(), str, view);
        }
    }

    public static final void a0(o oVar, View view, String str, Boolean bool) {
        if (Intrinsics.e(bool, Boolean.TRUE)) {
            oVar.Y(view, oVar.X(str));
        }
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        o oVar;
        Intrinsics.j(layout, "layout");
        View childAt = layout.getChildAt(0);
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String title = searchResultBodyN.getTitle();
        String title2 = (title == null || StringsKt__StringsKt.z0(title)) ? "-" : searchResultBodyN.getTitle();
        String description = StringsKt__StringsKt.z0(searchResultBodyN.getDescription()) ? "-" : searchResultBodyN.getDescription();
        String imageUrl = searchResultBodyN.getImageUrl();
        String nineteen = searchResultBodyN.getNineteen();
        String nineteen2 = (nineteen == null || StringsKt__StringsKt.z0(nineteen)) ? "N" : searchResultBodyN.getNineteen();
        int iD = searchResultBodyN.D();
        int iM = searchResultBodyN.m();
        ((TextView) childAt.findViewById(2131367154)).setText(title2);
        ((TextView) childAt.findViewById(2131363190)).setText(description);
        ImageView imageView = (ImageView) childAt.findViewById(2131364186);
        if (iy0.s.J(nineteen2, "Y", true)) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) childAt.findViewById(2131363052);
        RoundedImageView roundedImageViewFindViewById = childAt.findViewById(2131362143);
        this.background = roundedImageViewFindViewById;
        if (roundedImageViewFindViewById != null) {
            roundedImageViewFindViewById.setRound(12);
        }
        childAt.findViewById(2131362154).setRound(12);
        t.INSTANCE.a().z(2131235466);
        if (imageUrl == null || imageUrl.length() <= 0) {
            oVar = this;
            imageView2.setImageResource(2131235466);
        } else {
            Intrinsics.g(childAt);
            a0.d<String> dVarV = V(childAt);
            Intrinsics.g(imageView2);
            oVar = this;
            oVar.y(imageUrl, imageView2, iD, iM, 2131235466, dVarV);
        }
        SearchResultFooter contentFooter = oVar.getAttachment().getContentFooter();
        if (contentFooter != null) {
            Intrinsics.g(childAt);
            oVar.j(contentFooter, childAt);
        }
        Intrinsics.g(childAt);
        oVar.H(childAt, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
    }

    public final a0.d<String> V(final View rootView) {
        return new a0.d() { // from class: rn.m
            public final void onResult(Object obj) {
                o.W(this.C, rootView, (String) obj);
            }
        };
    }

    public final String X(String url) {
        return url + "blurred";
    }

    public final void Y(View rootView, String blurredUrl) {
        if (rootView == null) {
            return;
        }
        com.kakao.talk.imagekiller.f fVar = new com.kakao.talk.imagekiller.f(getActivity(), (j.g) null);
        fVar.F(Bitmap.Config.RGB_565);
        fVar.v(com.kakao.talk.imagekiller.e.i(e.b.Thumbnail));
        fVar.w(false);
        fVar.o(new f.a(blurredUrl, "default"), this.background);
    }

    public final void Z(Context context, final String url, final View rootView) {
        a0.a.h(new a(url, this), new a0.d() { // from class: rn.n
            public final void onResult(Object obj) {
                o.a0(this.C, rootView, url, (Boolean) obj);
            }
        });
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        layout.addView(getInflater().inflate(2131558983, layout, false));
    }

    @Override // rn.t
    public void j(SearchResultFooter footer, View rootView) {
        List<SearchResultButton> listD;
        Intrinsics.j(footer, "footer");
        Intrinsics.j(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(2131362996);
        if (viewFindViewById == null || (listD = footer.d()) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
        SearchResultButton searchResultButton = listD.get(0);
        if (searchResultButton != null) {
            View viewFindViewById2 = viewFindViewById.findViewById(2131362997);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            K(viewFindViewById2, searchResultButton, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "b1")}));
        }
        if (listD.size() == 1) {
            View viewFindViewById3 = viewFindViewById.findViewById(2131362997);
            Intrinsics.h(viewFindViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
            ((LinearLayout) viewFindViewById3).setBackgroundResource(2131235502);
        } else {
            View viewFindViewById4 = viewFindViewById.findViewById(2131362997);
            Intrinsics.h(viewFindViewById4, "null cannot be cast to non-null type android.widget.LinearLayout");
            ((LinearLayout) viewFindViewById4).setBackgroundResource(2131235495);
        }
        if (listD.size() > 1) {
            rootView.findViewById(2131363264).setVisibility(0);
            SearchResultButton searchResultButton2 = listD.get(1);
            View viewFindViewById5 = viewFindViewById.findViewById(2131362998);
            viewFindViewById5.setVisibility(0);
            Intrinsics.g(viewFindViewById5);
            K(viewFindViewById5, searchResultButton2, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "b2")}));
            viewFindViewById5.setBackgroundResource(2131235496);
        }
    }
}
