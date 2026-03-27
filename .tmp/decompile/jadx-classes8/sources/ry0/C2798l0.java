package ry0;

import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import com.kakao.talk.db.model.chatlog.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import zf.i0;

/* JADX INFO: renamed from: hs.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QuickReplyChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\tJ\u0017\u0010#\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001bH\u0016¢\u0006\u0004\b)\u0010\u001dJ\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020*0%H\u0016¢\u0006\u0004\b+\u0010(J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u0011\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b0\u00101J\u0018\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\b\u0012\u0004\u0012\u0002080%H\u0016¢\u0006\u0004\b9\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lhs/l0;", "", "Lzf/i0;", "Lcom/kakao/talk/db/model/chatlog/c;", "lastChatLog", "<init>", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "LOp/c;", "v", "()LOp/c;", "", "getUserId", "()J", "getChatRoomId", "", "e", "()I", "getId", "Y", "()Ljava/lang/Long;", "", "p", "()Ljava/lang/String;", "B", "Lorg/json/JSONObject;", "t", "()Lorg/json/JSONObject;", "", "f", "()Z", "Q", "h", "r", "C", "target", "F", "(Lzf/i0;)Z", "", "Lcom/kakao/talk/chat/mention/Mention;", "g", "()Ljava/util/List;", "R", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "y", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "o", "()Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "N", "()Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "other", "a", "(Lhs/l0;)I", "Lcom/kakao/talk/chat/mention/AllMention;", "d", "()Lcom/kakao/talk/chat/mention/AllMention;", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "getSpoilers", "Lcom/kakao/talk/db/model/chatlog/c;", "b", "()Lcom/kakao/talk/db/model/chatlog/c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2798l0 implements Comparable<C2798l0>, i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final c lastChatLog;

    public C2798l0(c cVar) {
        Intrinsics.j(cVar, "lastChatLog");
        this.lastChatLog = cVar;
    }

    public String B() {
        return this.lastChatLog.B();
    }

    public Op.c C() {
        return this.lastChatLog.C();
    }

    public int E() {
        return i0.a.g(this);
    }

    public boolean F(i0 target) {
        Intrinsics.j(target, "target");
        return this.lastChatLog.F(target);
    }

    public boolean I() {
        return i0.a.d(this);
    }

    public AiChatBotCommandAttachment N() {
        return null;
    }

    public boolean O() {
        return i0.a.e(this);
    }

    public boolean Q() {
        return this.lastChatLog.Q();
    }

    public boolean R() {
        return false;
    }

    public boolean U() {
        return i0.a.b(this);
    }

    public Long Y() {
        return this.lastChatLog.s1();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2798l0 other) {
        Intrinsics.j(other, "other");
        return Intrinsics.m(getId(), other.getId());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getLastChatLog() {
        return this.lastChatLog;
    }

    public AllMention d() {
        return null;
    }

    public int e() {
        return this.lastChatLog.getCreatedAt();
    }

    public boolean f() {
        return this.lastChatLog.f();
    }

    public List<Mention> g() {
        return CollectionsKt.emptyList();
    }

    public long getChatRoomId() {
        return this.lastChatLog.getChatRoomId();
    }

    public long getId() {
        return this.lastChatLog.getId();
    }

    public List<Spoiler> getSpoilers() {
        return CollectionsKt.emptyList();
    }

    public long getUserId() {
        return this.lastChatLog.getUserId();
    }

    public String h() {
        return this.lastChatLog.h();
    }

    public int n() {
        return i0.a.a(this);
    }

    public EmojiAttachment o() {
        return new EmojiAttachment(0, 0, (List) null, 7, (DefaultConstructorMarker) null);
    }

    public String p() {
        return this.lastChatLog.p();
    }

    public String r() {
        return this.lastChatLog.r();
    }

    public boolean s() {
        return i0.a.c(this);
    }

    public JSONObject t() {
        return this.lastChatLog.get_attachmentJson();
    }

    public Op.c v() {
        return this.lastChatLog.v();
    }

    public List<EmojiInfo> y() {
        return CollectionsKt.emptyList();
    }
}
