package rn;

import IZ.a0;
import L00.Z0;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultFooter;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.imagekiller.e;
import com.kakao.talk.imagekiller.f;
import com.kakao.talk.imagekiller.j;
import com.kakao.talk.util.ImageUtils;
import com.kakao.talk.widget.RoundedImageView;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MovieSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\f2\n\u0010\u0018\u001a\u00020\u0015\"\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010 \u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!JS\u0010*\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J-\u0010-\u001a\b\u0012\u0004\u0012\u00020#0,2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010.J1\u00100\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010/\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u00101J7\u00102\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010=\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lrn/l;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "Landroid/content/Context;", "context", "", "width", "height", "", "h", "(Landroid/content/Context;II)[I", "ids", "d0", "([I)V", "Landroid/view/View;", "rootView", "", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;", "imageList", "Y", "(Landroid/view/View;Ljava/util/List;)V", "index", "", "url", "w", "link", "playTime", "", "useSimpleLayer", "X", "(Landroid/view/View;ILjava/lang/String;IILjava/lang/String;IZ)V", "LIZ/a0$d;", "V", "(Landroid/view/View;II)LIZ/a0$d;", "blurredUrl", "a0", "(Landroid/view/View;Ljava/lang/String;II)V", "b0", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;II)V", "Z", "(Ljava/lang/String;)Ljava/lang/String;", "m", "I", "maxImageCount", "n", "minImageCount", "o", "[I", "frameIds", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int maxImageCount;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int minImageCount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int[] frameIds;

    /* JADX INFO: compiled from: MovieSearchViewItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"rn/l$a", "LIZ/a0$b;", "", "b", "()Ljava/lang/Boolean;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends a0.b<Boolean> {
        public final /* synthetic */ String C;
        public final /* synthetic */ l D;

        public a(String str, l lVar) {
            this.C = str;
            this.D = lVar;
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            Bitmap bitmapA;
            Bitmap bitmapB = L00.m.b(this.C, "default");
            return (bitmapB == null || (bitmapA = ImageUtils.a(bitmapB, 30)) == null) ? Boolean.FALSE : Boolean.valueOf(L00.m.e(bitmapA, this.D.Z(this.C), "default"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
        this.maxImageCount = 5;
        this.minImageCount = 2;
        this.frameIds = new int[5];
    }

    public static final void W(l lVar, View view, int i, int i2, String str) {
        if (str == null) {
            return;
        }
        String strZ = lVar.Z(str);
        if (Z0.q(com.kakao.talk.util.n.r(strZ, "default"))) {
            lVar.a0(view, strZ, i, i2);
        } else {
            lVar.b0(lVar.getActivity(), str, view, i, i2);
        }
    }

    public static final void c0(l lVar, View view, String str, int i, int i2, Boolean bool) {
        if (Intrinsics.e(bool, Boolean.TRUE)) {
            lVar.a0(view, lVar.Z(str), i, i2);
        }
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        int i = 0;
        View childAt = layout.getChildAt(0);
        View viewFindViewById = layout.findViewById(2131363946);
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        List<SearchResultBody.SearchResultImage> listX = searchResultBodyN.x();
        if (listX != null) {
            Intrinsics.g(childAt);
            Y(childAt, listX);
        }
        String title = searchResultBodyN.getTitle();
        String description = searchResultBodyN.getDescription();
        String star = searchResultBodyN.getStar();
        if (title != null && !StringsKt__StringsKt.z0(title)) {
            ((TextView) childAt.findViewById(2131367154)).setText(title);
        }
        if (!StringsKt__StringsKt.z0(description)) {
            ((TextView) childAt.findViewById(2131363190)).setText(description);
        }
        if (star != null && !StringsKt__StringsKt.z0(star)) {
            TextView textView = (TextView) childAt.findViewById(2131366705);
            textView.setText(star);
            textView.setVisibility(0);
        }
        List<SearchResultBody.SearchResultDescription> listJ = searchResultBodyN.j();
        if (listJ != null) {
            while (i < listJ.size() && i < 2) {
                SearchResultBody.SearchResultDescription searchResultDescription = listJ.get(i);
                String title2 = searchResultDescription.getTitle();
                String description2 = searchResultDescription.getDescription();
                i++;
                ((TextView) childAt.findViewById(getActivity().getResources().getIdentifier("detail_desc_title" + i, "id", getActivity().getPackageName()))).setText(title2);
                ((TextView) childAt.findViewById(getActivity().getResources().getIdentifier("detail_desc_text" + i, "id", getActivity().getPackageName()))).setText(description2);
            }
        }
        SearchResultFooter contentFooter = getAttachment().getContentFooter();
        if (contentFooter != null) {
            Intrinsics.g(childAt);
            j(contentFooter, childAt);
        }
        Intrinsics.g(viewFindViewById);
        H(viewFindViewById, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
    }

    public final a0.d<String> V(final View rootView, final int width, final int height) {
        return new a0.d() { // from class: rn.j
            public final void onResult(Object obj) {
                l.W(this.C, rootView, width, height, (String) obj);
            }
        };
    }

    public final void X(View rootView, int index, String url, int w, int h, String link, int playTime, boolean useSimpleLayer) {
        if (url == null || url.length() == 0) {
            return;
        }
        View viewFindViewById = rootView.findViewById(this.frameIds[index]);
        ImageView imageView = (ImageView) viewFindViewById.findViewById(2131367124);
        a0.d<String> dVarV = index == 0 ? V(rootView, w, h) : null;
        Intrinsics.g(imageView);
        y(url, imageView, w, h, 2131231640, dVarV);
        View viewFindViewById2 = viewFindViewById.findViewById(2131365664);
        Intrinsics.i(viewFindViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById2;
        if (playTime != 0) {
            ((ImageView) viewFindViewById.findViewById(2131365824)).setVisibility(0);
            if (useSimpleLayer) {
                frameLayout.setBackgroundColor(D2.b.getColor(getActivity(), 2131099815));
            } else {
                frameLayout.setBackgroundColor(D2.b.getColor(getActivity(), 2131101440));
            }
        } else {
            frameLayout.setBackgroundResource(0);
        }
        Intrinsics.g(viewFindViewById);
        I(viewFindViewById, link, "", kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "i" + (index + 1))}));
    }

    public final void Y(View rootView, List<SearchResultBody.SearchResultImage> imageList) {
        int i;
        if (imageList.size() >= this.maxImageCount) {
            ((ViewStub) rootView.findViewById(2131365357)).inflate();
            i = this.maxImageCount;
        } else {
            ((ViewStub) rootView.findViewById(2131365358)).inflate();
            i = this.minImageCount;
            if (imageList.get(imageList.size() - 1).d() != 0) {
                Collections.swap(imageList, 1, imageList.size() - 1);
            }
        }
        int i2 = 0;
        while (i2 < i) {
            SearchResultBody.SearchResultImage searchResultImage = imageList.get(i2);
            int iD = searchResultImage.d();
            String imageUrl = searchResultImage.getImageUrl();
            int iE = searchResultImage.e();
            int iA = searchResultImage.a();
            String link = searchResultImage.getLink();
            l lVar = this;
            View view = rootView;
            lVar.X(view, i2, imageUrl, iE, iA, link, iD, i == this.minImageCount);
            i2++;
            this = lVar;
            rootView = view;
        }
    }

    public final String Z(String url) {
        return url + "blur";
    }

    public final void a0(View rootView, String blurredUrl, int width, int height) {
        RoundedImageView roundedImageViewFindViewById;
        if (rootView == null || (roundedImageViewFindViewById = rootView.findViewById(2131362143)) == null) {
            return;
        }
        roundedImageViewFindViewById.setRound(12);
        RoundedImageView roundedImageViewFindViewById2 = rootView.findViewById(2131362154);
        if (roundedImageViewFindViewById2 != null) {
            roundedImageViewFindViewById2.setRound(12);
        }
        com.kakao.talk.imagekiller.f fVar = new com.kakao.talk.imagekiller.f(getActivity(), (j.g) null);
        fVar.F(Bitmap.Config.RGB_565);
        fVar.v(com.kakao.talk.imagekiller.e.i(e.b.Thumbnail));
        fVar.w(false);
        f.a aVar = new f.a(blurredUrl, "default");
        aVar.u(width);
        aVar.s(height);
        fVar.o(aVar, roundedImageViewFindViewById);
    }

    public final void b0(Context context, final String url, final View rootView, final int width, final int height) {
        a0.a.h(new a(url, this), new a0.d() { // from class: rn.k
            public final void onResult(Object obj) {
                l.c0(this.C, rootView, url, width, height, (Boolean) obj);
            }
        });
    }

    public final void d0(int... ids) {
        int length = ids.length;
        for (int i = 0; i < length; i++) {
            this.frameIds[i] = ids[i];
        }
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        layout.addView(getInflater().inflate(2131558982, layout, false));
        d0(2131363964, 2131363965, 2131363966, 2131363967, 2131363968);
    }

    @Override // rn.t
    public int[] h(Context context, int width, int height) {
        Intrinsics.j(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131167215);
        int[] iArr = {(int) (f * (width / height)), dimensionPixelSize};
        float f = dimensionPixelSize;
        return iArr;
    }
}
