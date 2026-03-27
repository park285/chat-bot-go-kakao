package rn;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultFooter;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.widget.ProfileView;
import eA.C1938i;
import java.util.List;
import java.util.Random;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: LuckySearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Deprecated
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u0014J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010\u0014R\u0018\u0010*\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010 R\u0016\u0010/\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010 R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00108\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010BR\u0014\u0010E\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010=R\u0014\u0010G\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\bF\u0010)¨\u0006H"}, d2 = {"Lrn/h;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "", "Y", "()V", "", "url", "U", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "layout", "g", "(Landroid/view/ViewGroup;)V", "R", "jumpUrl", "v", "(Ljava/lang/String;)V", "u", "", "V", "()I", "W", "()Ljava/lang/String;", "X", "Z", "Lcom/kakao/talk/widget/ProfileView;", "profileView", "Landroid/widget/TextView;", "textView", "T", "(Lcom/kakao/talk/widget/ProfileView;Landroid/widget/TextView;)V", "a0", "m", "Ljava/lang/String;", "myResult", "", "n", "resultOpened", "o", "sharedFromResultCard", "Landroid/view/View;", "p", "Landroid/view/View;", "beforeOpenView", "q", "afterOpenView", "r", "I", "colorCount", "s", "colorIndex", "", "t", "[I", "backgroundDrawableResouceId", "", "[[Ljava/lang/String;", "backgroundDivideRectColor", "[Ljava/lang/String;", "sharedFromResultCardColor", "w", "colorRectResourceId", "x", "typeRank", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String myResult;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean resultOpened;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean sharedFromResultCard;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public View beforeOpenView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public View afterOpenView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int colorCount;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int colorIndex;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final int[] backgroundDrawableResouceId;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final String[][] backgroundDivideRectColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final String[] sharedFromResultCardColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int[] colorRectResourceId;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final String typeRank;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
        this.colorCount = 4;
        this.backgroundDrawableResouceId = new int[]{2131235357, 2131235358, 2131235359, 2131235360};
        this.backgroundDivideRectColor = new String[][]{new String[]{"#e8a3a1", "#f5ada9", "#e2a09c", "#eda7a4"}, new String[]{"#eec18e", "#f5ca9a", "#edbb82", "#f4c58f"}, new String[]{"#abb9e0", "#bac6e8", "#a6b4de", "#b2bfe6"}, new String[]{"#a9d0b0", "#b8dbbe", "#a3ccab", "#b1d6b7"}};
        this.sharedFromResultCardColor = new String[]{"#dcdcdc", "#e7e7e7", "#d5d5d5", "#e2e2e2"};
        this.colorRectResourceId = new int[]{2131362887, 2131362888, 2131362889, 2131362890};
        this.typeRank = "1";
        String strW = W();
        this.myResult = strW;
        if (strW == null || strW.length() == 0) {
            this.myResult = X();
            if (this.sharedFromResultCard) {
                this.resultOpened = true;
            }
        } else {
            this.resultOpened = true;
        }
        this.colorIndex = V();
    }

    private final String U(String url) {
        return N20.d.a.a(url, CollectionsKt.arrayListOf(new R2.e[]{new R2.e("showresult", "true")}));
    }

    private final void Y() {
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog != null) {
            JSONObject jSONObject = chatLog.get_attachmentJson();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("luckyResult", this.myResult);
            } catch (JSONException unused) {
            }
            chatLog.f2(jSONObject.toString());
            Q(chatLog);
        }
    }

    public static final void b0(h hVar, ViewGroup viewGroup, View view) {
        EnumC1925a.C002.action(39).f(kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")})).h();
        if (!hVar.resultOpened) {
            hVar.Y();
            hVar.Z(viewGroup);
        } else {
            String link = hVar.getAttachment().getLink();
            if (link != null) {
                hVar.u(hVar.U(link));
            }
        }
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (getAttachment().d() == null) {
            return;
        }
        if (this.resultOpened) {
            Z(layout);
        } else {
            a0(layout);
        }
    }

    public final void T(ProfileView profileView, TextView textView) {
        if (!this.sharedFromResultCard) {
            Friend friendG = com.kakao.talk.myprofile.data.a.a.g();
            ProfileView.load$default(profileView, friendG.getId(), friendG.getProfileImageUrl(), 0, 4, (Object) null);
            textView.setText(this.myResult);
            return;
        }
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        String type = searchResultBodyN.getType();
        if (Intrinsics.e((type == null || StringsKt__StringsKt.z0(type)) ? this.typeRank : searchResultBodyN.getType(), this.typeRank)) {
            profileView.load(2131235450);
            textView.setText(getActivity().getString(2132025522));
        } else {
            profileView.load(2131235451);
            textView.setText(getActivity().getString(2132025521));
        }
    }

    public final int V() {
        JSONObject jSONObject;
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog == null || (jSONObject = chatLog.get_attachmentJson()) == null) {
            return 0;
        }
        int iOptInt = jSONObject.optInt("lucky_random_color", -1);
        if (iOptInt != -1) {
            return iOptInt;
        }
        int iNextInt = new Random().nextInt(this.colorCount);
        try {
            jSONObject.put("lucky_random_color", iNextInt);
        } catch (JSONException unused) {
        }
        chatLog.f2(jSONObject.toString());
        Q(chatLog);
        return iNextInt;
    }

    public final String W() {
        JSONObject jSONObject;
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog == null || (jSONObject = chatLog.get_attachmentJson()) == null) {
            return null;
        }
        return jSONObject.optString("luckyResult", "");
    }

    public final String X() {
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return null;
        }
        JsonPrimitive myId = searchResultBodyN.getMyId();
        Long lS = myId != null ? Ry0.k.s(myId) : null;
        this.sharedFromResultCard = lS == null || lS.longValue() != 0;
        List<SearchResultBody.SearchResultGameResult> listK = searchResultBodyN.k();
        if (listK != null) {
            int size = listK.size();
            for (int i = 0; i < size; i++) {
                SearchResultBody.SearchResultGameResult searchResultGameResult = listK.get(i);
                JsonPrimitive id = searchResultGameResult.getId();
                Long lS2 = id != null ? Ry0.k.s(id) : null;
                long userId = C0989d.a(Kp.b.a).getUserId();
                if (lS2 != null && userId == lS2.longValue()) {
                    return searchResultGameResult.getDescription();
                }
            }
        }
        return getActivity().getString(2132025720);
    }

    public final void Z(ViewGroup layout) {
        View view = this.beforeOpenView;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.afterOpenView == null) {
            View viewInflate = getInflater().inflate(2131558962, layout, false);
            this.afterOpenView = viewInflate;
            layout.addView(viewInflate);
        }
        View view2 = this.afterOpenView;
        if (view2 != null) {
            ProfileView profileView = (ProfileView) view2.findViewById(2131365925);
            TextView textView = (TextView) view2.findViewById(2131365153);
            Intrinsics.g(profileView);
            Intrinsics.g(textView);
            T(profileView, textView);
            int i = this.colorCount;
            for (int i2 = 0; i2 < i; i2++) {
                View viewFindViewById = view2.findViewById(this.colorRectResourceId[i2]);
                if (this.sharedFromResultCard) {
                    viewFindViewById.setBackgroundColor(Color.parseColor(this.sharedFromResultCardColor[i2]));
                } else {
                    viewFindViewById.setBackgroundColor(Color.parseColor(this.backgroundDivideRectColor[this.colorIndex][i2]));
                }
            }
            SearchResultFooter contentFooter = getAttachment().getContentFooter();
            if (contentFooter != null) {
                j(contentFooter, view2);
            }
            H(view2, getAttachment(), kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
            this.resultOpened = true;
        }
    }

    public final void a0(final ViewGroup layout) {
        View view = this.beforeOpenView;
        if (view != null) {
            ImageView imageView = (ImageView) view.findViewById(2131365152);
            imageView.setImageDrawable(D2.b.getDrawable(getActivity(), this.backgroundDrawableResouceId[this.colorIndex]));
            imageView.setVisibility(0);
            view.setOnClickListener(new View.OnClickListener() { // from class: rn.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    h.b0(this.C, layout, view2);
                }
            });
        }
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        if (this.resultOpened) {
            View viewInflate = getInflater().inflate(2131558962, layout, false);
            this.afterOpenView = viewInflate;
            layout.addView(viewInflate);
        } else {
            View viewInflate2 = getInflater().inflate(2131558963, layout, false);
            this.beforeOpenView = viewInflate2;
            layout.addView(viewInflate2);
        }
    }

    @Override // rn.t
    public void u(String jumpUrl) {
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog == null || jumpUrl == null) {
            return;
        }
        Tp.a.a.b(new C1938i(29, new Object[]{U(jumpUrl), Long.valueOf(chatLog.getId())}));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // rn.t
    public void v(String jumpUrl) throws NoWhenBranchMatchedException {
        Intrinsics.j(jumpUrl, "jumpUrl");
        super.u(jumpUrl);
    }
}
