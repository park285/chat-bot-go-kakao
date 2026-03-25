package rn;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultHeader;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: MediaSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lrn/i;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        int i;
        SearchResultHeader.SearchResultHeaderImage headerImages;
        Intrinsics.j(layout, "layout");
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String title = searchResultBodyN.getTitle();
        String defaultDescription = searchResultBodyN.getDefaultDescription();
        String imageUrl = searchResultBodyN.getImageUrl();
        String badgeUrl = searchResultBodyN.getBadgeUrl();
        int iD = searchResultBodyN.D();
        int iM = searchResultBodyN.m();
        float f = iM / iD;
        ImageView imageView = (ImageView) layout.findViewById(2131367124);
        FrameLayout frameLayout = (FrameLayout) layout.findViewById(2131367132);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (imageUrl == null || StringsKt__StringsKt.z0(imageUrl)) {
            i = 8;
            frameLayout.setVisibility(8);
        } else {
            if (f > 0.0f) {
                frameLayout.getLayoutParams().height = (int) (layout.getContext().getResources().getDimensionPixelSize(2131165462) * f);
            }
            if (imageUrl == null) {
                imageUrl = "";
            }
            Intrinsics.g(imageView);
            i = 8;
            t.A(this, imageUrl, imageView, iD, iM, 2131231640, null, null, 96, null);
        }
        ((TextView) layout.findViewById(2131367154)).setText(title);
        ((TextView) layout.findViewById(2131363190)).setText(defaultDescription);
        layout.setContentDescription(title + "," + defaultDescription + "," + App.I.a().getResources().getString(2132025485));
        if (badgeUrl != null && !StringsKt__StringsKt.z0(badgeUrl)) {
            ImageView imageView2 = (ImageView) layout.findViewById(2131362164);
            imageView2.setVisibility(0);
            if (badgeUrl == null) {
                badgeUrl = "";
            }
            Intrinsics.g(imageView2);
            x(badgeUrl, imageView2, 2131231641);
        }
        List<SearchResultBody.SearchResultDescription> listJ = searchResultBodyN.j();
        if (listJ != null && !listJ.isEmpty()) {
            layout.findViewById(2131363196).setVisibility(0);
            int i2 = 0;
            while (i2 < listJ.size() && i2 < 3) {
                SearchResultBody.SearchResultDescription searchResultDescription = listJ.get(i2);
                String title2 = searchResultDescription.getTitle();
                String description = searchResultDescription.getDescription();
                i2++;
                ((RelativeLayout) layout.findViewById(getActivity().getResources().getIdentifier("detail_desc" + i2, "id", getActivity().getPackageName()))).setVisibility(0);
                TextView textView = (TextView) layout.findViewById(getActivity().getResources().getIdentifier("detail_desc_title" + i2, "id", getActivity().getPackageName()));
                textView.setText(title2);
                if (title2 == null || StringsKt__StringsKt.z0(title2)) {
                    textView.setVisibility(i);
                } else {
                    textView.setVisibility(0);
                }
                ((TextView) layout.findViewById(getActivity().getResources().getIdentifier("detail_desc_text" + i2, "id", getActivity().getPackageName()))).setText(description);
            }
        }
        SearchResultHeader contentHeader = getAttachment().getContentHeader();
        if (contentHeader != null && (headerImages = contentHeader.getHeaderImages()) != null) {
            ImageView imageView3 = (ImageView) layout.findViewById(2131364118);
            imageView3.setVisibility(0);
            Context context = layout.getContext();
            Intrinsics.i(context, "getContext(...)");
            String imageUrl2 = headerImages.getImageUrl();
            if (imageUrl2 == null) {
                imageUrl2 = "";
            }
            Intrinsics.g(imageView3);
            t.D(this, context, imageUrl2, imageView3, headerImages.f(), headerImages.c(), 2131231640, null, 64, null);
            Object parent = imageView3.getParent();
            Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
            H((View) parent, headerImages, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "i1")}));
        }
        H(layout, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        layout.addView(getInflater().inflate(2131558981, layout, false));
    }
}
