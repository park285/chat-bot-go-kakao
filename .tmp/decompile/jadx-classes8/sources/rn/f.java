package rn;

import L00.Y0;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultHeader;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ListSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Lrn/f;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "U", "V", "", "message", "", "T", "(Ljava/lang/String;)Z", "url", "S", "(Ljava/lang/String;)Ljava/lang/String;", "", "m", "I", "listItemStartIndex", "n", "listItemCount", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int listItemStartIndex;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int listItemCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (getAttachment().d() == null) {
            return;
        }
        U(layout);
        V(layout);
    }

    public final String S(String url) {
        String strSubstring;
        if (iy0.s.Y(url, "http://", false, 2, (Object) null)) {
            strSubstring = url.substring(7, url.length());
            Intrinsics.i(strSubstring, "substring(...)");
        } else {
            strSubstring = url;
        }
        if (!iy0.s.I(url, "/", false, 2, (Object) null)) {
            return strSubstring;
        }
        String strSubstring2 = strSubstring.substring(0, strSubstring.length() - 1);
        Intrinsics.i(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public final boolean T(String message) {
        Pattern pattern = com.kakao.talk.util.i.f0;
        if (message == null) {
            message = "";
        }
        return pattern.matcher(message).find();
    }

    public final void U(ViewGroup layout) {
        SearchResultHeader contentHeader = getAttachment().getContentHeader();
        if (contentHeader == null) {
            return;
        }
        SearchResultHeader.SearchResultHeaderImage headerImages = contentHeader.getHeaderImages();
        if (headerImages == null) {
            layout.getChildAt(0).setVisibility(8);
            return;
        }
        View childAt = layout.getChildAt(0);
        ImageView imageView = (ImageView) childAt.findViewById(2131364118);
        Context context = childAt.getContext();
        Intrinsics.i(context, "getContext(...)");
        String imageUrl = headerImages.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "";
        }
        Intrinsics.g(imageView);
        t.D(this, context, imageUrl, imageView, headerImages.f(), headerImages.c(), 2131231640, null, 64, null);
        imageView.setContentDescription(getAttachment().getQueryKeyword() + "," + childAt.getContext().getResources().getString(2132018470));
        Object parent = imageView.getParent();
        Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
        H((View) parent, headerImages, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "i1")}));
        int iE = headerImages.e();
        if (iE != 0) {
            if (iE == -1) {
                View viewFindViewById = childAt.findViewById(2131365822);
                if (viewFindViewById != null) {
                    s50.h.e(viewFindViewById);
                }
                View viewFindViewById2 = childAt.findViewById(2131367582);
                if (viewFindViewById2 != null) {
                    s50.h.e(viewFindViewById2);
                }
                View viewFindViewById3 = childAt.findViewById(2131364364);
                if (viewFindViewById3 != null) {
                    s50.h.o(viewFindViewById3);
                    return;
                }
                return;
            }
            View viewFindViewById4 = childAt.findViewById(2131365822);
            if (viewFindViewById4 != null) {
                s50.h.o(viewFindViewById4);
            }
            TextView textView = (TextView) childAt.findViewById(2131367582);
            textView.setText(Y0.a.i(iE));
            Intrinsics.g(textView);
            s50.h.o(textView);
            View viewFindViewById5 = childAt.findViewById(2131364364);
            if (viewFindViewById5 != null) {
                s50.h.e(viewFindViewById5);
            }
        }
    }

    public final void V(ViewGroup layout) {
        int i;
        View view;
        String strS;
        int i2 = this.listItemCount;
        int i3 = 0;
        while (i3 < i2) {
            SearchResultBody searchResultBodyN = n(i3);
            if (searchResultBodyN == null) {
                i = i2;
            } else {
                String title = searchResultBodyN.getTitle();
                String defaultDescription = searchResultBodyN.getDefaultDescription();
                String imageUrl = searchResultBodyN.getImageUrl();
                View childAt = layout.getChildAt(this.listItemStartIndex + i3);
                ImageView imageView = (ImageView) childAt.findViewById(2131367124);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                View viewFindViewById = childAt.findViewById(2131367132);
                View viewFindViewById2 = childAt.findViewById(2131363264);
                if (i3 == this.listItemCount - 1) {
                    viewFindViewById2.setVisibility(8);
                }
                if (imageUrl == null || StringsKt__StringsKt.z0(imageUrl)) {
                    i = i2;
                    view = childAt;
                    viewFindViewById.setVisibility(8);
                } else {
                    int dimensionPixelSize = layout.getContext().getResources().getDimensionPixelSize(2131166227);
                    int iD = searchResultBodyN.D();
                    int iM = searchResultBodyN.m();
                    if (iD == 0) {
                        iD = dimensionPixelSize;
                    }
                    if (iM == 0) {
                        iM = dimensionPixelSize;
                    }
                    float f = iM / iD;
                    int i4 = f > 1.0f ? (int) (dimensionPixelSize * f) : dimensionPixelSize;
                    viewFindViewById.getLayoutParams().width = dimensionPixelSize;
                    viewFindViewById.getLayoutParams().height = i4;
                    if (imageUrl == null) {
                        imageUrl = "";
                    }
                    Intrinsics.g(imageView);
                    i = i2;
                    view = childAt;
                    t.A(this, imageUrl, imageView, searchResultBodyN.D(), searchResultBodyN.m(), 2131231641, null, null, 96, null);
                }
                ((TextView) view.findViewById(2131367154)).setText(title);
                TextView textView = (TextView) view.findViewById(2131363190);
                if (T(defaultDescription)) {
                    strS = S(defaultDescription == null ? "" : defaultDescription);
                } else {
                    strS = defaultDescription;
                }
                textView.setText(strS);
                view.setContentDescription(title + "," + defaultDescription + "," + App.I.a().getResources().getString(2132025485));
                Intrinsics.g(view);
                StringBuilder sb = new StringBuilder();
                sb.append("r");
                sb.append(i3 + 1);
                H(view, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", sb.toString())}));
            }
            i3++;
            i2 = i;
        }
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        List<SearchResultBody> listD = getAttachment().d();
        if (listD == null) {
            return;
        }
        layout.removeAllViews();
        if (getAttachment().getContentHeader() != null) {
            getInflater().inflate(2131558960, layout, true);
            this.listItemStartIndex = 1;
        }
        int size = listD.size();
        for (int i = 0; i < size; i++) {
            getInflater().inflate(2131558980, layout, true);
            this.listItemCount++;
        }
    }
}
