package Fo;

import Eo.MemberMentionItem;
import Eo.m;
import L00.F2;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.ProfileView;
import es.C2355r1;
import hN.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mf.O3;
import ry0.C2730t;

/* JADX INFO: renamed from: Fo.c, reason: from toString */
/* JADX INFO: compiled from: MemberMentionViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LFo/c;", "LFo/d;", "LEo/h;", "Les/r1;", "binding", "<init>", "(Les/r1;)V", "item", "", "isMentioned", "Lhp/t;", "chatRoom", "", "b", "(LEo/h;ZLhp/t;)V", "a", "(LEo/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/talk/widget/ProfileView;", "profileView", "Lcom/kakao/talk/db/model/Friend;", "member", "c", "(Lcom/kakao/talk/widget/ProfileView;Lcom/kakao/talk/db/model/Friend;Lhp/t;)V", "Les/r1;", "getBinding", "()Les/r1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class MemberMentionViewHolder implements d<MemberMentionItem> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final C2355r1 binding;

    public MemberMentionViewHolder(C2355r1 c2355r1) {
        Intrinsics.j(c2355r1, "binding");
        this.binding = c2355r1;
    }

    public void a(MemberMentionItem item) {
        Intrinsics.j(item, "item");
        Friend member = item.getMember();
        ThemeView themeView = this.binding.d;
        Context context = themeView.getContext();
        Intrinsics.i(context, "getContext(...)");
        themeView.setBackground(m.a(context));
        ProfileView.load$default(this.binding.f, member.getId(), member.getFullProfileImageUrl(), 0, 4, (Object) null);
        ProfileView profileView = this.binding.f;
        Intrinsics.i(profileView, "profileView");
        F2.F(profileView, member.Y0());
        this.binding.e.setMeBadge(member.u());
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
    public final void b(Eo.MemberMentionItem r8, boolean r9, ry0.C2730t r10) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Fo.MemberMentionViewHolder.b(Eo.h, boolean, hp.t):void");
    }

    public final void c(ProfileView profileView, Friend member, C2730t chatRoom) {
        if (O3.q(chatRoom)) {
            if (q.y().t(q.y().c(chatRoom.getLinkId()), member.getId())) {
                ProfileView.setBadgeResource$default(profileView, 2131234224, 0, 2, (Object) null);
                return;
            }
            if (member.S0()) {
                ProfileView.setBadgeResource$default(profileView, 2131234226, 0, 2, (Object) null);
                return;
            }
            if (member.M()) {
                ProfileView.setBadgeResource$default(profileView, 2131234225, 0, 2, (Object) null);
            } else if (member.R0()) {
                ProfileView.setBadgeResource$default(profileView, 2131234223, 0, 2, (Object) null);
            } else {
                profileView.clearBadge();
            }
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MemberMentionViewHolder) && Intrinsics.e(this.binding, ((MemberMentionViewHolder) other).binding);
    }

    public int hashCode() {
        return this.binding.hashCode();
    }

    public String toString() {
        return "MemberMentionViewHolder(binding=" + this.binding + ")";
    }
}
