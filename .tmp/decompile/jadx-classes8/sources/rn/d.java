package rn;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.openlink.db.model.OpenLinkProfile;
import com.kakao.talk.widget.ProfileView;
import eA.C1938i;
import java.util.HashMap;
import java.util.List;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.JsonPrimitive;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C2730t;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: GameSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\"\u0010'\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\u001d\u0010&R\"\u0010+\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010&¨\u0006,"}, d2 = {"Lrn/d;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "", "jumpUrl", "v", "(Ljava/lang/String;)V", "u", "T", "()V", "X", "url", "U", "(Ljava/lang/String;)Ljava/lang/String;", "", "m", "Z", "resultOpened", "n", "sharedFromResultCard", "Landroid/widget/LinearLayout;", "o", "Landroid/widget/LinearLayout;", "W", "()Landroid/widget/LinearLayout;", "(Landroid/widget/LinearLayout;)V", "beforeOpenView", "p", "V", "Y", "afterOpenView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean resultOpened;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean sharedFromResultCard;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public LinearLayout beforeOpenView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public LinearLayout afterOpenView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
        T();
    }

    public static final void a0(d dVar, View view) {
        HashMap map = new HashMap();
        map.put("t", "r1");
        EnumC1925a.C002.action(45).f(map).h();
        dVar.X();
        dVar.V().setVisibility(0);
        dVar.W().setVisibility(8);
    }

    @Override // rn.t
    public void R(ViewGroup layout) {
        final d dVar;
        String resultText;
        String description;
        Intrinsics.j(layout, "layout");
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        ImageView imageView = (ImageView) W().findViewById(2131364006);
        SearchResultBody.SearchResultCover cover = searchResultBodyN.getCover();
        if (cover != null) {
            String imageUrl = cover.getImageUrl();
            String str = imageUrl == null ? "" : imageUrl;
            Intrinsics.g(imageView);
            dVar = this;
            dVar.z(str, imageView, searchResultBodyN.D(), searchResultBodyN.m(), 2131231640, ImageView.ScaleType.FIT_CENTER, null);
        } else {
            dVar = this;
        }
        dVar.W().setOnClickListener(new View.OnClickListener() { // from class: rn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.a0(this.C, view);
            }
        });
        long userId = C0989d.a(Kp.b.a).getUserId();
        List<SearchResultBody.SearchResultGameResult> listK = searchResultBodyN.k();
        Friend friendG = null;
        if (listK != null) {
            int size = listK.size();
            resultText = "";
            description = resultText;
            for (int i = 0; i < size; i++) {
                SearchResultBody.SearchResultGameResult searchResultGameResult = listK.get(i);
                JsonPrimitive id = searchResultGameResult.getId();
                Long lS = id != null ? Ry0.k.s(id) : null;
                if (lS != null && userId == lS.longValue()) {
                    resultText = searchResultGameResult.getResultText();
                    description = searchResultGameResult.getDescription();
                }
            }
        } else {
            resultText = "";
            description = resultText;
        }
        SearchResultBody.SearchResultDefaultResult defaultResult = searchResultBodyN.getDefaultResult();
        if (defaultResult != null) {
            if (resultText == null || resultText.length() == 0) {
                resultText = defaultResult.getResultText();
            }
            if (description == null || description.length() == 0) {
                description = defaultResult.getDescription();
            }
        }
        ProfileView profileViewFindViewById = dVar.V().findViewById(2131365925);
        TextView textView = (TextView) dVar.V().findViewById(2131364007);
        TextView textView2 = (TextView) dVar.V().findViewById(2131364005);
        View viewFindViewById = dVar.V().findViewById(2131365668);
        com.kakao.talk.activity.chatroom.e activity = dVar.getActivity();
        Intrinsics.h(activity, "null cannot be cast to non-null type com.kakao.talk.activity.chatroom.ChatRoomFragmentHolder");
        C2730t c2730tN3 = activity.B3().N3();
        if (C2844b.p(c2730tN3.y1())) {
            OpenLinkProfile openLinkProfileB = hN.q.y().b(c2730tN3.getLinkId());
            if (openLinkProfileB != null) {
                friendG = new Friend(openLinkProfileB);
            }
        } else {
            friendG = com.kakao.talk.myprofile.data.a.a.g();
        }
        KO.o oVarA = KO.o.l.a(c2730tN3, friendG);
        Intrinsics.g(profileViewFindViewById);
        oVarA.p(profileViewFindViewById);
        if (resultText != null && !StringsKt__StringsKt.z0(resultText)) {
            textView.setVisibility(0);
            textView.setText(resultText);
            viewFindViewById.setVisibility(0);
        }
        if (description != null && !StringsKt__StringsKt.z0(description)) {
            textView2.setVisibility(0);
            textView2.setText(description);
            viewFindViewById.setVisibility(0);
        }
        dVar.f(dVar.getAttachment().getContentFooter(), dVar.V(), false);
        LinearLayout linearLayoutV = dVar.V();
        String link = searchResultBodyN.getLink();
        dVar.I(linearLayoutV, (link == null || StringsKt__StringsKt.z0(link)) ? dVar.getAttachment().getLink() : searchResultBodyN.getLink(), "", kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
        if (dVar.resultOpened) {
            dVar.V().setVisibility(0);
            dVar.W().setVisibility(8);
        } else {
            dVar.V().setVisibility(4);
            dVar.W().setVisibility(0);
        }
    }

    public final void T() {
        JSONObject jSONObject;
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog == null || (jSONObject = chatLog.get_attachmentJson()) == null) {
            return;
        }
        boolean zJ = iy0.s.J(jSONObject.optString("resultOpen", ""), "open", true);
        this.resultOpened = zJ;
        if (zJ) {
            return;
        }
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        JsonPrimitive myId = searchResultBodyN.getMyId();
        Long lS = myId != null ? Ry0.k.s(myId) : null;
        boolean z = lS == null || lS.longValue() != 0;
        this.sharedFromResultCard = z;
        if (z) {
            this.resultOpened = true;
        }
    }

    public final String U(String url) {
        return N20.d.a.a(url, kotlin.collections.i.listOf(new R2.e("showresult", "true")));
    }

    public final LinearLayout V() {
        LinearLayout linearLayout = this.afterOpenView;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.B("afterOpenView");
        return null;
    }

    public final LinearLayout W() {
        LinearLayout linearLayout = this.beforeOpenView;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.B("beforeOpenView");
        return null;
    }

    public final void X() {
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog != null) {
            JSONObject jSONObject = chatLog.get_attachmentJson();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("resultOpen", "open");
            } catch (JSONException unused) {
            }
            chatLog.f2(jSONObject.toString());
            Q(chatLog);
        }
    }

    public final void Y(LinearLayout linearLayout) {
        Intrinsics.j(linearLayout, "<set-?>");
        this.afterOpenView = linearLayout;
    }

    public final void Z(LinearLayout linearLayout) {
        Intrinsics.j(linearLayout, "<set-?>");
        this.beforeOpenView = linearLayout;
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        View viewInflate = getInflater().inflate(2131558961, layout, false);
        layout.addView(viewInflate);
        Y((LinearLayout) viewInflate.findViewById(2131362017));
        Z((LinearLayout) viewInflate.findViewById(2131362192));
        if (this.resultOpened) {
            V().setVisibility(0);
            W().setVisibility(8);
        } else {
            V().setVisibility(4);
            W().setVisibility(0);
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
