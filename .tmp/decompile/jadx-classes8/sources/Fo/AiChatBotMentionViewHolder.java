package Fo;

import Eo.AiChatBotMentionItem;
import Eo.m;
import L00.F2;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.ProfileTextView;
import com.kakao.talk.widget.ProfileView;
import es.C2355r1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C0800d;
import ry0.C2730t;

/* JADX INFO: renamed from: Fo.a, reason: from toString */
/* JADX INFO: compiled from: AiChatBotMentionViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LFo/a;", "LFo/d;", "LEo/a;", "Les/r1;", "binding", "<init>", "(Les/r1;)V", "item", "", "isMentioned", "Lhp/t;", "chatRoom", "", "b", "(LEo/a;ZLhp/t;)V", "a", "(LEo/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/talk/widget/ProfileTextView;", "profileView", "Lcom/kakao/talk/db/model/Friend;", "member", "c", "(Lcom/kakao/talk/widget/ProfileTextView;Lcom/kakao/talk/db/model/Friend;Lhp/t;)V", "Les/r1;", "getBinding", "()Les/r1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class AiChatBotMentionViewHolder implements d<AiChatBotMentionItem> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final C2355r1 binding;

    public AiChatBotMentionViewHolder(C2355r1 c2355r1) {
        Intrinsics.j(c2355r1, "binding");
        this.binding = c2355r1;
    }

    public void a(AiChatBotMentionItem item) {
        Intrinsics.j(item, "item");
        Friend bot = item.getBot();
        ThemeView themeView = this.binding.d;
        Context context = themeView.getContext();
        Intrinsics.i(context, "getContext(...)");
        themeView.setBackground(m.a(context));
        ProfileView.load$default(this.binding.f, bot.getId(), bot.getFullProfileImageUrl(), 0, 4, (Object) null);
        ProfileView profileView = this.binding.f;
        Intrinsics.i(profileView, "profileView");
        F2.F(profileView, bot.Y0());
        P40.a aVar = P40.a.a;
        ConstraintLayout constraintLayout = this.binding.c;
        Intrinsics.i(constraintLayout, "container");
        P40.a.p(aVar, constraintLayout, (String) null, 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(Eo.AiChatBotMentionItem r7, boolean r8, ry0.C2730t r9) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Fo.AiChatBotMentionViewHolder.b(Eo.a, boolean, hp.t):void");
    }

    public final void c(ProfileTextView profileView, Friend member, C2730t chatRoom) {
        C0800d c0800d = C0800d.a;
        if (c0800d.e(chatRoom) && c0800d.d(chatRoom, member.getId())) {
            profileView.setChatBotBadge();
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AiChatBotMentionViewHolder) && Intrinsics.e(this.binding, ((AiChatBotMentionViewHolder) other).binding);
    }

    public int hashCode() {
        return this.binding.hashCode();
    }

    public String toString() {
        return "AiChatBotMentionViewHolder(binding=" + this.binding + ")";
    }
}
