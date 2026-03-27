package rn;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: RankListSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lrn/p;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "", "message", "", "V", "(Ljava/lang/String;)Z", "url", "U", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "Landroid/graphics/Typeface;", "S", "()Landroid/graphics/Typeface;", "rank", "Landroid/content/Context;", "context", "", "T", "(Ljava/lang/String;Landroid/content/Context;)I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class p extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    private final String U(String url) {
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

    private final boolean V(String message) {
        return com.kakao.talk.util.i.f0.matcher(message).find();
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        int i;
        int i2;
        String str;
        int i3;
        View view;
        List<SearchResultBody> list;
        String str2;
        ViewGroup viewGroup = layout;
        Intrinsics.j(viewGroup, "layout");
        List<SearchResultBody> listD = getAttachment().d();
        if (listD == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            SearchResultBody searchResultBody = listD.get(i4);
            String rank = searchResultBody.getRank();
            String title = searchResultBody.getTitle();
            String description = searchResultBody.getDescription();
            String imageUrl = searchResultBody.getImageUrl();
            String star = searchResultBody.getStar();
            View childAt = viewGroup.getChildAt(i4);
            ImageView imageView = (ImageView) childAt.findViewById(2131367124);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            View viewFindViewById = childAt.findViewById(2131367132);
            View viewFindViewById2 = childAt.findViewById(2131363264);
            if (i4 == viewGroup.getChildCount() - 1) {
                viewFindViewById2.setVisibility(4);
            }
            TextView textView = (TextView) childAt.findViewById(2131366111);
            textView.setText(rank);
            textView.setTypeface(S());
            Context context = viewGroup.getContext();
            Intrinsics.i(context, "getContext(...)");
            textView.setTextColor(T(rank, context));
            TextView textView2 = (TextView) childAt.findViewById(2131367154);
            textView2.setText(title);
            if (imageUrl == null || StringsKt__StringsKt.z0(imageUrl)) {
                i = childCount;
                i2 = i4;
                str = description;
                i3 = 8;
                view = childAt;
                list = listD;
                str2 = star;
                viewFindViewById.setVisibility(8);
            } else {
                int dimensionPixelSize = viewGroup.getContext().getResources().getDimensionPixelSize(2131167187);
                int iD = searchResultBody.D();
                int iM = searchResultBody.m();
                if (iD == 0) {
                    iD = dimensionPixelSize;
                }
                float f = (iM == 0 ? dimensionPixelSize : iM) / iD;
                int i5 = f > 1.0f ? (int) (dimensionPixelSize * f) : dimensionPixelSize;
                viewFindViewById.getLayoutParams().width = dimensionPixelSize;
                viewFindViewById.getLayoutParams().height = i5;
                if (imageUrl == null) {
                    imageUrl = "";
                }
                Intrinsics.g(imageView);
                i = childCount;
                view = childAt;
                i2 = i4;
                str = description;
                i3 = 8;
                list = listD;
                str2 = star;
                t.A(this, imageUrl, imageView, searchResultBody.D(), searchResultBody.m(), 2131231641, null, null, 96, null);
                textView2.setPadding(textView2.getPaddingLeft(), (int) (Resources.getSystem().getDisplayMetrics().density * 3.0f), textView2.getPaddingRight(), textView2.getPaddingBottom());
            }
            TextView textView3 = (TextView) view.findViewById(2131363190);
            if (V(str)) {
                textView3.setTextColor(D2.b.getColor(App.I.a(), 2131100490));
                textView3.setText(U(str));
            } else {
                textView3.setText(str);
            }
            TextView textView4 = (TextView) view.findViewById(2131366705);
            if (str2 == null || StringsKt__StringsKt.z0(str2)) {
                textView4.setVisibility(i3);
            } else {
                textView4.setText(str2);
            }
            view.setContentDescription(title + "," + str + "," + App.I.a().getResources().getString(2132025485));
            Intrinsics.g(view);
            i4 = i2 + 1;
            StringBuilder sb = new StringBuilder();
            sb.append("r");
            sb.append(i4);
            H(view, searchResultBody, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", sb.toString())}));
            viewGroup = layout;
            listD = list;
            childCount = i;
        }
    }

    public final Typeface S() {
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(App.I.a().getAssets(), "fonts/roboto_number_light.ttf");
        Intrinsics.i(typefaceCreateFromAsset, "createFromAsset(...)");
        return typefaceCreateFromAsset;
    }

    public final int T(String rank, Context context) {
        int iC = r50.j.c(rank, 0);
        return (1 > iC || iC >= 4) ? D2.b.getColor(context, 2131100485) : D2.b.getColor(context, 2131102272);
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        List<SearchResultBody> listD = getAttachment().d();
        if (listD == null) {
            return;
        }
        layout.removeAllViews();
        int size = listD.size();
        for (int i = 0; i < size; i++) {
            layout.addView(getInflater().inflate(2131558984, layout, false));
        }
    }
}
