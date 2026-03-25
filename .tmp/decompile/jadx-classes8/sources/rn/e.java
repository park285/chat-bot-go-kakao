package rn;

import Df.T1;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultTag;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.nex3z.flowlayout.FlowLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001*B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0003¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010\u001dJ\u0017\u0010(\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b(\u0010\u001d¨\u0006+"}, d2 = {"Lrn/e;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "Landroid/content/Context;", "context", "", "width", "height", "", "h", "(Landroid/content/Context;II)[I", "o", "(Landroid/content/Context;)[I", "Landroid/view/View;", "item", "W", "(Landroid/view/View;)V", "w", "contentArea", "T", "(Landroid/view/View;IILandroid/view/View;)V", "", "Lcom/kakao/talk/bubble/sharp/model/SearchResultTag;", "tags", "S", "(Landroid/view/View;Ljava/util/List;)V", "U", "V", "m", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        List<SearchResultBody> listD = getAttachment().d();
        if (listD == null) {
            return;
        }
        View childAt = layout.getChildAt(0);
        if (T1.Q1.a(getAttachment())) {
            Intrinsics.g(childAt);
            W(childAt);
            return;
        }
        int size = listD.size();
        if (size == 1) {
            Intrinsics.g(childAt);
            V(childAt);
        } else if (size == 2) {
            Intrinsics.g(childAt);
            U(childAt);
        } else {
            if (size != 3) {
                return;
            }
            Intrinsics.g(childAt);
            U(childAt);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void S(View item, List<SearchResultTag> tags) {
        FlowLayout flowLayoutFindViewById = item.findViewById(2131366909);
        flowLayoutFindViewById.removeAllViews();
        if (tags != null) {
            List<SearchResultTag> list = tags;
            if (!list.isEmpty()) {
                flowLayoutFindViewById.setVisibility(0);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                SearchResultTag searchResultTag = tags.get(i);
                String tagName = searchResultTag.getTagName();
                String tagLink = searchResultTag.getTagLink();
                View viewInflate = getInflater().inflate(2131558974, (ViewGroup) flowLayoutFindViewById, false);
                Intrinsics.h(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText("#" + tagName);
                textView.setTag(tagLink);
                textView.setContentDescription(tagName);
                P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                I(textView, tagLink, "", kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "tg")}));
                flowLayoutFindViewById.addView(textView);
            }
        }
    }

    public final void T(View item, int w, int h, View contentArea) {
        int[] iArrO;
        if (w == 0 || h == 0) {
            iArrO = o(getActivity());
        } else {
            Context context = item.getContext();
            Intrinsics.i(context, "getContext(...)");
            iArrO = h(context, w, h);
        }
        ViewGroup.LayoutParams layoutParams = contentArea.getLayoutParams();
        Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = iArrO[0];
        layoutParams2.height = iArrO[1];
        contentArea.setLayoutParams(layoutParams2);
    }

    public final void U(View item) {
        List<SearchResultBody> listD = getAttachment().d();
        if (listD != null) {
            int i = 0;
            while (i < listD.size() && i < 3) {
                SearchResultBody searchResultBody = listD.get(i);
                String imageUrl = searchResultBody.getImageUrl();
                App.a aVar = App.I;
                Resources resources = aVar.a().getResources();
                i++;
                ImageView imageView = (ImageView) item.findViewById(resources.getIdentifier("thumbnail" + i, "id", aVar.a().getPackageName()));
                if (imageUrl == null) {
                    imageUrl = "";
                }
                Intrinsics.g(imageView);
                t.A(this, imageUrl, imageView, searchResultBody.D(), searchResultBody.m(), 2131231640, null, null, 96, null);
                imageView.setContentDescription(getAttachment().getQueryKeyword() + "," + resources.getString(2132018470));
                Object parent = imageView.getParent();
                Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
                H((View) parent, searchResultBody, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r" + i)}));
            }
        }
    }

    public final void V(View item) {
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String imageUrl = searchResultBodyN.getImageUrl();
        ImageView imageView = (ImageView) item.findViewById(2131367124);
        View viewFindViewById = item.findViewById(2131363946);
        Context context = item.getContext();
        Intrinsics.i(context, "getContext(...)");
        if (imageUrl == null) {
            imageUrl = "";
        }
        Intrinsics.g(imageView);
        C(context, imageUrl, imageView, searchResultBodyN.D(), searchResultBodyN.m(), 2131231640, viewFindViewById);
        imageView.setContentDescription(getAttachment().getQueryKeyword() + "," + item.getContext().getResources().getString(2132018470));
        Object parent = imageView.getParent();
        Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
        H((View) parent, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
    }

    public final void W(View item) {
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String imageUrl = searchResultBodyN.getImageUrl();
        String title = searchResultBodyN.getTitle();
        String description = searchResultBodyN.getDescription();
        int iD = searchResultBodyN.D();
        int iM = searchResultBodyN.m();
        ImageView imageView = (ImageView) item.findViewById(2131367124);
        TextView textView = (TextView) item.findViewById(2131367154);
        TextView textView2 = (TextView) item.findViewById(2131363122);
        Intrinsics.g(imageView);
        T(item, iD, iM, imageView);
        S(item, getAttachment().j());
        textView.setText(title);
        textView2.setText(description);
        imageView.setImageDrawable(new ColorDrawable(D2.b.getColor(imageView.getContext(), 2131099747)));
        yK.e.u(yK.c.a.f(), imageUrl, imageView, (yK.d) null, 4, (Object) null);
        H(item, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r4")}));
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        View viewInflate;
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        List<SearchResultBody> listD = getAttachment().d();
        if (listD == null) {
            return;
        }
        if (T1.Q1.a(getAttachment())) {
            viewInflate = getInflater().inflate(2131558979, layout, false);
        } else {
            int size = listD.size();
            viewInflate = size != 1 ? size != 2 ? size != 3 ? getInflater().inflate(2131558978, layout, false) : getInflater().inflate(2131558978, layout, false) : getInflater().inflate(2131558977, layout, false) : getInflater().inflate(2131558986, layout, false);
        }
        if (viewInflate != null) {
            layout.addView(viewInflate);
        }
    }

    @Override // rn.t
    public int[] h(Context context, int width, int height) {
        Intrinsics.j(context, "context");
        float fMax = Math.max(Math.min(height / width, 1.3f), 0.2f);
        int i = o(context)[0];
        return new int[]{i, (int) (i * fMax)};
    }

    @Override // rn.t
    public int[] o(Context context) {
        Intrinsics.j(context, "context");
        Resources resources = context.getResources();
        return new int[]{getMaxWidthOfImageInSearchChatBubble() - (resources.getDimensionPixelSize(2131167228) * 2), resources.getDimensionPixelSize(2131167210) - (resources.getDimensionPixelSize(2131167228) * 2)};
    }
}
