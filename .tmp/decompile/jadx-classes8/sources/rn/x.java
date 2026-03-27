package rn;

import android.app.Activity;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: VListSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lrn/x;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        String str;
        int i;
        View view;
        ViewGroup viewGroup = layout;
        Intrinsics.j(viewGroup, "layout");
        List<SearchResultBody> listD = getAttachment().d();
        int i2 = 1;
        if (listD == null || !listD.isEmpty()) {
            int childCount = viewGroup.getChildCount();
            int i3 = 0;
            while (i3 < childCount) {
                SearchResultBody searchResultBodyN = n(i3);
                if (searchResultBodyN != null) {
                    String title = searchResultBodyN.getTitle();
                    String defaultDescription = searchResultBodyN.getDefaultDescription();
                    String imageUrl = searchResultBodyN.getImageUrl();
                    int iT = searchResultBodyN.t();
                    View childAt = viewGroup.getChildAt(i3);
                    ImageView imageView = (ImageView) childAt.findViewById(2131367124);
                    View viewFindViewById = childAt.findViewById(2131363264);
                    View viewFindViewById2 = childAt.findViewById(2131367132);
                    if (i3 == viewGroup.getChildCount() - i2) {
                        viewFindViewById.setVisibility(8);
                    }
                    if (imageUrl == null || StringsKt__StringsKt.z0(imageUrl)) {
                        str = defaultDescription;
                        i = iT;
                        view = childAt;
                        viewFindViewById2.setVisibility(8);
                    } else {
                        Intrinsics.g(imageView);
                        str = defaultDescription;
                        i = iT;
                        view = childAt;
                        t.A(this, imageUrl, imageView, searchResultBodyN.D(), searchResultBodyN.m(), 2131231641, null, null, 96, null);
                    }
                    if (i == -1) {
                        View viewFindViewById3 = view.findViewById(2131365822);
                        if (viewFindViewById3 != null) {
                            s50.h.e(viewFindViewById3);
                        }
                        View viewFindViewById4 = view.findViewById(2131367582);
                        if (viewFindViewById4 != null) {
                            s50.h.e(viewFindViewById4);
                        }
                        View viewFindViewById5 = view.findViewById(2131364364);
                        if (viewFindViewById5 != null) {
                            s50.h.o(viewFindViewById5);
                        }
                    } else {
                        View viewFindViewById6 = view.findViewById(2131365822);
                        if (viewFindViewById6 != null) {
                            s50.h.o(viewFindViewById6);
                        }
                        View viewFindViewById7 = view.findViewById(2131364364);
                        if (viewFindViewById7 != null) {
                            s50.h.e(viewFindViewById7);
                        }
                    }
                    ((TextView) view.findViewById(2131367154)).setText(Html.fromHtml(title));
                    ((TextView) view.findViewById(2131363190)).setText(Html.fromHtml(str));
                    view.setContentDescription(title + "," + str + "," + App.I.a().getResources().getString(2132025485));
                    Intrinsics.g(view);
                    StringBuilder sb = new StringBuilder();
                    sb.append("r");
                    sb.append(i3 + 1);
                    H(view, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", sb.toString())}));
                }
                i3++;
                viewGroup = layout;
                i2 = 1;
            }
        }
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        List<SearchResultBody> listD = getAttachment().d();
        int size = listD != null ? listD.size() : 0;
        for (int i = 0; i < size; i++) {
            layout.addView(getInflater().inflate(2131558987, layout, false));
        }
    }
}
