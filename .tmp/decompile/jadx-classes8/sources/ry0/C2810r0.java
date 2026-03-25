package ry0;

import Fh.e;
import Op.c;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import com.kakao.talk.db.model.chatlog.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import zf.i0;

/* JADX INFO: renamed from: hs.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WriteStatusChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0017H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0017H\u0096\u0001¢\u0006\u0004\b!\u0010\u0019J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0096\u0001¢\u0006\u0004\b\"\u0010\u0019J\u0010\u0010#\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b#\u0010\fJ\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010(H\u0096\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b+\u0010\u001fJ\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020,0$H\u0096\u0001¢\u0006\u0004\b-\u0010'J\u0010\u0010.\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b.\u0010\u0013J\u0010\u0010/\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b/\u0010\u001fJ\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002000$H\u0096\u0001¢\u0006\u0004\b1\u0010'J\u0010\u00103\u001a\u000202H\u0096\u0001¢\u0006\u0004\b3\u00104J\u0012\u00106\u001a\u0004\u0018\u000105H\u0096\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b8\u0010\u001fJ\u0010\u00109\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b9\u0010\u0013J\u0010\u0010:\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b:\u0010\u001fJ\u0010\u0010;\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b;\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lhs/r0;", "Lzf/i0;", "LFh/e;", "writeStatus", "<init>", "(LFh/e;)V", "target", "", "F", "(Lzf/i0;)Z", "LOp/c;", "v", "()LOp/c;", "", "getUserId", "()J", "getChatRoomId", "", "e", "()I", "getId", "Y", "()Ljava/lang/Long;", "", "p", "()Ljava/lang/String;", "B", "Lorg/json/JSONObject;", "t", "()Lorg/json/JSONObject;", "f", "()Z", "Q", "h", "r", "C", "", "Lcom/kakao/talk/chat/mention/Mention;", "g", "()Ljava/util/List;", "Lcom/kakao/talk/chat/mention/AllMention;", "d", "()Lcom/kakao/talk/chat/mention/AllMention;", "R", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "getSpoilers", "n", "O", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "y", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "o", "()Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "N", "()Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "s", "E", "U", "I", "D", "LFh/e;", "a", "()LFh/e;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2810r0 implements i0 {
    public final /* synthetic */ w C;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final e writeStatus;

    public C2810r0(e eVar) {
        Intrinsics.j(eVar, "writeStatus");
        this.C = new w();
        this.writeStatus = eVar;
    }

    public String B() {
        return this.C.B();
    }

    public c C() {
        return this.C.C();
    }

    public int E() {
        return this.C.E();
    }

    public boolean F(i0 target) {
        Intrinsics.j(target, "target");
        return (target instanceof C2810r0) && Intrinsics.e(this.writeStatus, ((C2810r0) target).writeStatus);
    }

    public boolean I() {
        return this.C.I();
    }

    public AiChatBotCommandAttachment N() {
        return this.C.getAiChatBotCommandAttachment();
    }

    public boolean O() {
        return this.C.O();
    }

    public boolean Q() {
        return this.C.Q();
    }

    public boolean R() {
        return this.C.getMarkdown();
    }

    public boolean U() {
        return this.C.U();
    }

    public Long Y() {
        return this.C.getThreadId();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getWriteStatus() {
        return this.writeStatus;
    }

    public AllMention d() {
        return this.C.getAllMention();
    }

    public int e() {
        return this.C.getCreatedAt();
    }

    public boolean f() {
        return this.C.f();
    }

    public List<Mention> g() {
        return this.C.g();
    }

    public long getChatRoomId() {
        return this.C.getChatRoomId();
    }

    public long getId() {
        return this.C.getId();
    }

    public List<Spoiler> getSpoilers() {
        return this.C.getSpoilers();
    }

    public long getUserId() {
        return this.C.getUserId();
    }

    public String h() {
        return this.C.h();
    }

    public int n() {
        return this.C.n();
    }

    public EmojiAttachment o() {
        return this.C.getEmojiAttachment();
    }

    public String p() {
        return this.C.p();
    }

    public String r() {
        return this.C.r();
    }

    public boolean s() {
        return this.C.s();
    }

    public JSONObject t() {
        return this.C.get_attachmentJson();
    }

    public c v() {
        return this.C.v();
    }

    public List<EmojiInfo> y() {
        return this.C.y();
    }
}
