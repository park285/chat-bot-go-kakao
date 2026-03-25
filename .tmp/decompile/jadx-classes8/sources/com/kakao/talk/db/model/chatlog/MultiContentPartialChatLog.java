package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.bubble.multiphoto.MultiPhotoAttachment;
import com.kakao.talk.db.model.chatlog.MultiContentPartialChatLog;
import com.kakao.talk.secret.LocoCipherHelper;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.l, reason: from toString */
/* JADX INFO: compiled from: MultiContentPartialChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 _2\u00020\u0001:\u0001`B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u000eJ\u001a\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010\u000eR\u001b\u0010,\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010\u001bR\"\u00102\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\n\"\u0004\b0\u00101R*\u00107\u001a\u00020\b2\u0006\u00103\u001a\u00020\b8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u0010\n\"\u0004\b6\u00101R*\u0010<\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00048\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010)\u001a\u0004\b9\u0010\u000e\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010H\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010)\u001a\u0004\bF\u0010\u000e\"\u0004\bG\u0010;R\u0016\u0010L\u001a\u0004\u0018\u00010I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0016\u0010P\u001a\u0004\u0018\u00010M8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0016\u0010R\u001a\u0004\u0018\u00010M8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010OR\u0016\u0010T\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0011R\u0014\u0010V\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0011R\u0014\u0010X\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0011R\u0016\u0010Z\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u0011R\u0014\u0010\\\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u0011R\u0014\u0010^\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\n¨\u0006a"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/l;", "Lcom/kakao/talk/db/model/chatlog/c;", "Lcom/kakao/talk/db/model/chatlog/m;", "parent", "", "position", "<init>", "(Lcom/kakao/talk/db/model/chatlog/m;I)V", "", "getId", "()J", "getChatRoomId", "getUserId", "e", "()I", "", "h", "()Ljava/lang/String;", "", "isExpired", "()Z", "LOp/c;", "v", "()LOp/c;", "B1", "Lorg/json/JSONObject;", "t", "()Lorg/json/JSONObject;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "D0", "(Lcom/kakao/talk/db/model/chatlog/c;)I", "toString", "i2", "Lcom/kakao/talk/db/model/chatlog/m;", "w2", "()Lcom/kakao/talk/db/model/chatlog/m;", "x2", "I", "y2", "Lkotlin/Lazy;", "virtualAttachment", "A2", "J", "V0", "k2", "(J)V", "deletedAt", "value", "B2", "l1", "n2", "prevId", "C2", "m1", "o2", "(I)V", "referer", "LOp/a;", "P2", "LOp/a;", "J0", "()LOp/a;", "h2", "(LOp/a;)V", "chatRefererType", "Q2", "w1", "s2", "type", "Lcom/kakao/talk/secret/LocoCipherHelper$a;", "S0", "()Lcom/kakao/talk/secret/LocoCipherHelper$a;", "contentSecretInfo", "Ljava/io/File;", "t1", "()Ljava/io/File;", "thumbnailFile", "P0", "contentFile", "Q0", "contentFileKey", "j", "contentRelayToken", "v1", "thumbnailUrl", "u1", "thumbnailFileKey", "K0", "checkSum", "T0", "contentSize", "V2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class MultiContentPartialChatLog extends c {

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int X2 = 8;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public long deletedAt;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public long prevId;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public int referer;

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
    public Op.a chatRefererType;

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
    public int type;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata and from toString */
    public final m parent;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata and from toString */
    public final int position;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public final Lazy virtualAttachment;

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.l$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MultiContentPartialChatLog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/l$a;", "", "<init>", "()V", "Lcom/kakao/talk/db/model/chatlog/m;", "chatLog", "", "position", "Lcom/kakao/talk/db/model/chatlog/l;", "a", "(Lcom/kakao/talk/db/model/chatlog/m;I)Lcom/kakao/talk/db/model/chatlog/l;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final MultiContentPartialChatLog a(m chatLog, int position) {
            Intrinsics.j(chatLog, "chatLog");
            return new MultiContentPartialChatLog(chatLog, position);
        }

        public Companion() {
        }
    }

    public MultiContentPartialChatLog(m mVar, int i) {
        Intrinsics.j(mVar, "parent");
        this.parent = mVar;
        this.position = i;
        this.virtualAttachment = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.i0
            public final Object invoke() {
                return MultiContentPartialChatLog.z2(this.C);
            }
        });
        f2(y2().toString());
        this.deletedAt = mVar.getDeletedAt();
        this.prevId = mVar.getPrevId();
        this.referer = mVar.getReferer();
        this.chatRefererType = mVar.getChatRefererType();
        this.type = Op.c.INSTANCE.d(mVar.getType());
    }

    public static final JSONObject z2(MultiContentPartialChatLog multiContentPartialChatLog) throws JSONException {
        List<String> listC;
        String str;
        List<String> listF;
        String str2;
        List<Integer> listD;
        List<Integer> listL;
        List<Integer> listH;
        List<Integer> listJ;
        Integer num;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", multiContentPartialChatLog.h());
        jSONObject.put("k", multiContentPartialChatLog.j());
        jSONObject.put("cs", multiContentPartialChatLog.K0());
        jSONObject.put("s", multiContentPartialChatLog.T0());
        jSONObject.put("thumbnailUrl", multiContentPartialChatLog.v1());
        MultiPhotoAttachment multiPhotoAttachment = multiContentPartialChatLog.parent.getMultiPhotoAttachment();
        List<Integer> listJ2 = multiPhotoAttachment != null ? multiPhotoAttachment.j() : null;
        int i = multiContentPartialChatLog.position;
        if (listJ2 != null && (num = listJ2.get(i)) != null) {
            jSONObject.put("thumbnailWidth", num.intValue());
        }
        if (multiPhotoAttachment != null && (listJ = multiPhotoAttachment.j()) != null) {
            jSONObject.put("thumbnailWidth", listJ.get(multiContentPartialChatLog.position).intValue());
        }
        if (multiPhotoAttachment != null && (listH = multiPhotoAttachment.h()) != null) {
            jSONObject.put("thumbnailHeight", listH.get(multiContentPartialChatLog.position).intValue());
        }
        if (multiPhotoAttachment != null && (listL = multiPhotoAttachment.l()) != null) {
            jSONObject.put("w", listL.get(multiContentPartialChatLog.position).intValue());
        }
        if (multiPhotoAttachment != null && (listD = multiPhotoAttachment.d()) != null) {
            jSONObject.put("h", listD.get(multiContentPartialChatLog.position).intValue());
        }
        if (multiPhotoAttachment != null && (listF = multiPhotoAttachment.f()) != null && (str2 = listF.get(multiContentPartialChatLog.position)) != null) {
            jSONObject.put("mt", str2);
        }
        if (multiPhotoAttachment != null && (listC = multiPhotoAttachment.c()) != null && (str = listC.get(multiContentPartialChatLog.position)) != null) {
            jSONObject.put("cmt", str);
        }
        return jSONObject;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean B1() {
        return !StringsKt__StringsKt.z0(K0());
    }

    @Override // com.kakao.talk.db.model.chatlog.c, java.lang.Comparable
    /* JADX INFO: renamed from: D0 */
    public int compareTo(c other) {
        Intrinsics.j(other, "other");
        return this.parent.compareTo(other);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: J0, reason: from getter */
    public Op.a getChatRefererType() {
        return this.chatRefererType;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String K0() {
        List<String> listB;
        MultiPhotoAttachment multiPhotoAttachment = this.parent.getMultiPhotoAttachment();
        String str = (multiPhotoAttachment == null || (listB = multiPhotoAttachment.b()) == null) ? null : listB.get(this.position);
        return str == null ? "" : str;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public File P0() {
        return this.parent.y2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String Q0() {
        return this.parent.z2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public LocoCipherHelper.a S0() {
        return this.parent.S0();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public long T0() {
        return this.parent.A2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: V0, reason: from getter */
    public long getDeletedAt() {
        return this.deletedAt;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: e */
    public int getCreatedAt() {
        return this.parent.getCreatedAt();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public boolean equals(Object other) {
        return Intrinsics.e(this.parent, other);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public long getChatRoomId() {
        return this.parent.getChatRoomId();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public long getId() {
        return this.parent.getId();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public long getUserId() {
        return this.parent.getUserId();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String h() {
        return this.parent.E2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void h2(Op.a aVar) {
        Intrinsics.j(aVar, "<set-?>");
        this.chatRefererType = aVar;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public int hashCode() {
        return this.parent.hashCode();
    }

    public final boolean isExpired() {
        return this.parent.P2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String j() {
        return this.parent.L2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void k2(long j) {
        this.deletedAt = j;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: l1, reason: from getter */
    public long getPrevId() {
        return this.prevId;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: m1, reason: from getter */
    public int getReferer() {
        return this.referer;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void n2(long j) {
        this.prevId = j;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void o2(int i) {
        this.referer = i;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void s2(int i) {
        this.type = i;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: t */
    public JSONObject get_attachmentJson() {
        return y2();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public File t1() {
        return this.parent.I2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String toString() {
        return "MultiContentPartialChatLog(parent=" + this.parent + ", position=" + this.position + ", deletedAt=" + getDeletedAt() + ", prevId=" + getPrevId() + ", referer=" + getReferer() + ", chatRefererType=" + getChatRefererType() + ", type=" + getType() + ", attachment=" + getAttachment() + ")";
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String u1() {
        return this.parent.J2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public Op.c v() {
        return Ao.d.b(this.parent.v());
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String v1() {
        return this.parent.K2(this.position);
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: w1, reason: from getter */
    public int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final m getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public final JSONObject y2() {
        return (JSONObject) this.virtualAttachment.getValue();
    }
}
