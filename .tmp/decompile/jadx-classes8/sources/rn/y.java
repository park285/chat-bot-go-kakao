package rn;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VoteSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lrn/y;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class y extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        String str;
        SearchResultBody searchResultBody;
        String str2;
        List<SearchResultBody.SearchResultTeamInfo> list;
        int i;
        int i2;
        SearchResultBody.SearchResultTeamInfo searchResultTeamInfo;
        Intrinsics.j(layout, "layout");
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String time = searchResultBodyN.getTime();
        String str3 = "";
        if (time == null) {
            time = "";
        }
        String percentage = searchResultBodyN.getPercentage();
        if (percentage == null) {
            percentage = "";
        }
        List<SearchResultBody.SearchResultTeamInfo> listW = searchResultBodyN.w();
        int childCount = layout.getChildCount() - 1;
        int i3 = 0;
        while (i3 < childCount) {
            if (listW == null || (searchResultTeamInfo = listW.get(i3)) == null) {
                searchResultBody = searchResultBodyN;
                str2 = str3;
                list = listW;
                i = childCount;
                i2 = i3;
            } else {
                String imageUrl = searchResultTeamInfo.getImageUrl();
                if (imageUrl == null) {
                    imageUrl = str3;
                }
                String title = searchResultTeamInfo.getTitle();
                if (title == null) {
                    title = str3;
                }
                String description = searchResultTeamInfo.getDescription();
                if (description == null) {
                    description = str3;
                }
                String badge = searchResultTeamInfo.getBadge();
                String percentage2 = searchResultTeamInfo.getPercentage();
                String colorOfParty = searchResultTeamInfo.getColorOfParty();
                str2 = str3;
                if (colorOfParty != null) {
                    str3 = colorOfParty;
                }
                list = listW;
                String rank = searchResultTeamInfo.getRank();
                i = childCount;
                View childAt = layout.getChildAt(i3);
                i2 = i3;
                ImageView imageView = (ImageView) childAt.findViewById(2131367124);
                Intrinsics.g(imageView);
                searchResultBody = searchResultBodyN;
                x(imageUrl, imageView, 2131231641);
                ImageView imageView2 = (ImageView) childAt.findViewById(2131362164);
                if (badge != null && badge.length() > 0) {
                    Intrinsics.g(imageView2);
                    x(badge, imageView2, 2131231641);
                }
                ((TextView) childAt.findViewById(2131367154)).setText(title);
                TextView textView = (TextView) childAt.findViewById(2131363178);
                if (description.length() == 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(description);
                }
                TextView textView2 = (TextView) childAt.findViewById(2131365760);
                textView2.setText(percentage2);
                if (Intrinsics.e(rank, "1")) {
                    textView2.setTextColor(Color.parseColor("#FFF15544"));
                    ((TextView) childAt.findViewById(2131365759)).setTextColor(Color.parseColor("#FFF15544"));
                }
                View viewFindViewById = childAt.findViewById(2131364049);
                viewFindViewById.setBackgroundColor(Color.parseColor("#" + str3));
                float fMin = Math.min(100.0f, Math.max(r50.j.b(percentage2, 0.0f), 0.0f));
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = (int) ((fMin * (getMaxWidthOfImageInSearchChatBubble() - wx0.b.e(Resources.getSystem().getDisplayMetrics().density * 85.0f))) / 100.0f);
                viewFindViewById.setLayoutParams(layoutParams2);
                childAt.setContentDescription(title + description);
                Intrinsics.g(childAt);
                H(childAt, searchResultTeamInfo, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "i" + (i2 + 1))}));
            }
            i3 = i2 + 1;
            listW = list;
            str3 = str2;
            childCount = i;
            searchResultBodyN = searchResultBody;
        }
        SearchResultBody searchResultBody2 = searchResultBodyN;
        View childAt2 = layout.getChildAt(layout.getChildCount() - 1);
        TextView textView3 = (TextView) childAt2.findViewById(2131367144);
        if (percentage.length() == 0) {
            str = time;
        } else {
            str = time + " " + percentage + "%";
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, time.length(), 33);
        textView3.setText(spannableString);
        childAt2.setContentDescription(time + percentage);
        Intrinsics.g(childAt2);
        H(childAt2, searchResultBody2, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        List<SearchResultBody> listD = getAttachment().d();
        if (listD == null || !listD.isEmpty()) {
            layout.removeAllViews();
            SearchResultBody searchResultBodyN = n(0);
            if (searchResultBodyN == null) {
                return;
            }
            List<SearchResultBody.SearchResultTeamInfo> listW = searchResultBodyN.w();
            if (listW != null) {
                int size = listW.size();
                for (int i = 0; i < size; i++) {
                    layout.addView(getInflater().inflate(2131558970, layout, false));
                }
            }
            layout.addView(getInflater().inflate(2131558988, layout, false));
        }
    }
}
