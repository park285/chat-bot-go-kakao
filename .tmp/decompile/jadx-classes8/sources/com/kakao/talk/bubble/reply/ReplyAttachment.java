package com.kakao.talk.bubble.reply;

import My0.o;
import My0.p;
import Op.c;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Ry0.E;
import Ry0.b;
import Ry0.e;
import Ry0.k;
import Ry0.w;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.reply.ReplyAttachment;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chat.spoiler.Spoiler;
import iq.EnumC2825b;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.json.JSONException;
import org.json.JSONObject;
import yM.t;

/* JADX INFO: compiled from: ReplyAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\bO\b\u0007\u0018\u0000 \u0080\u00012\u00020\u0001:\u0003\u0080\u00019B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018B\u0011\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u0017\u0010\u001bB\u0099\u0001\b\u0010\u0012\u0006\u0010\u001c\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0017\u0010\u001fJ'\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0019¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0005¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u000f¢\u0006\u0004\b.\u0010+J\u000f\u0010/\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b/\u0010-J\r\u00100\u001a\u00020\u0007¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020%2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000f¢\u0006\u0004\b7\u0010+J\u000f\u00108\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b8\u0010-R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b?\u0010@\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bA\u0010:\u0012\u0004\bD\u0010@\u001a\u0004\bB\u0010<\"\u0004\bC\u0010>R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bE\u0010F\u0012\u0004\bJ\u0010@\u001a\u0004\bG\u0010-\"\u0004\bH\u0010IR(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bK\u0010&\u0012\u0004\bO\u0010@\u001a\u0004\bL\u00101\"\u0004\bM\u0010NR(\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bP\u0010:\u0012\u0004\bS\u0010@\u001a\u0004\bQ\u0010<\"\u0004\bR\u0010>R0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bT\u0010U\u0012\u0004\bZ\u0010@\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR0\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b[\u0010U\u0012\u0004\b^\u0010@\u001a\u0004\b\\\u0010W\"\u0004\b]\u0010YR(\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b_\u0010&\u0012\u0004\bb\u0010@\u001a\u0004\b`\u00101\"\u0004\ba\u0010NR(\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bc\u0010d\u0012\u0004\bh\u0010@\u001a\u0004\be\u0010+\"\u0004\bf\u0010gR*\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bi\u0010j\u0012\u0004\bo\u0010@\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR*\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bk\u0010p\u0012\u0004\bu\u0010@\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR0\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bv\u0010U\u0012\u0004\by\u0010@\u001a\u0004\bw\u0010W\"\u0004\bx\u0010YR\u001b\u0010|\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u0010z\u001a\u0004\b{\u0010+R\u001d\u0010}\u001a\u0004\u0018\u00010\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010z\u001a\u0004\bv\u0010)R\u0011\u0010\u007f\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b~\u0010+¨\u0006\u0081\u0001"}, d2 = {"Lcom/kakao/talk/bubble/reply/ReplyAttachment;", "", "", "srcLogId", "srcUserId", "", "srcMessage", "", "srcType", "srcLinkId", "", "Lcom/kakao/talk/chat/mention/Mention;", "srcMentions", "mentions", "attachType", "", "attachOnly", "Lkotlinx/serialization/json/JsonObject;", "attachContent", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "srcEmojis", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "srcSpoilers", "<init>", "(JJLjava/lang/String;IJLjava/util/List;Ljava/util/List;IZLkotlinx/serialization/json/JsonObject;Lcom/kakao/talk/chat/emoji/EmojiAttachment;Ljava/util/List;)V", "Lorg/json/JSONObject;", "json", "(Lorg/json/JSONObject;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJJLjava/lang/String;IJLjava/util/List;Ljava/util/List;IZLkotlinx/serialization/json/JsonObject;Lcom/kakao/talk/chat/emoji/EmojiAttachment;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "I", "(Lcom/kakao/talk/bubble/reply/ReplyAttachment;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "H", "()Lorg/json/JSONObject;", "z", "()Z", "w", "()Ljava/lang/String;", "x", "o", "E", "()I", "LOp/c;", "messageType", "attachment", "G", "(LOp/c;Lorg/json/JSONObject;Z)V", "y", "n", "a", "J", "q", "()J", "setSrcLogId", "(J)V", "getSrcLogId$annotations", "()V", "b", "v", "setSrcUserId", "getSrcUserId$annotations", "c", "Ljava/lang/String;", "s", "setSrcMessage", "(Ljava/lang/String;)V", "getSrcMessage$annotations", "d", "u", "setSrcType", "(I)V", "getSrcType$annotations", "e", "getSrcLinkId", "setSrcLinkId", "getSrcLinkId$annotations", "f", "Ljava/util/List;", "r", "()Ljava/util/List;", "setSrcMentions", "(Ljava/util/List;)V", "getSrcMentions$annotations", "g", "getMentions", "setMentions", "getMentions$annotations", "h", "getAttachType", "setAttachType", "getAttachType$annotations", "i", "Z", "m", "F", "(Z)V", "getAttachOnly$annotations", "j", "Lkotlinx/serialization/json/JsonObject;", "k", "()Lkotlinx/serialization/json/JsonObject;", "setAttachContent", "(Lkotlinx/serialization/json/JsonObject;)V", "getAttachContent$annotations", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "p", "()Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "setSrcEmojis", "(Lcom/kakao/talk/chat/emoji/EmojiAttachment;)V", "getSrcEmojis$annotations", "l", "t", "setSrcSpoilers", "getSrcSpoilers$annotations", "Lkotlin/Lazy;", "A", "isAttachmentValid", "attachJson", "C", "isValid", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ReplyAttachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int o = 8;

    @JvmField
    public static final KSerializer<Object>[] p;
    public static final b q;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long srcLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long srcUserId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String srcMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int srcType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long srcLinkId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<Mention> srcMentions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List<Mention> mentions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int attachType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean attachOnly;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public JsonObject attachContent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public EmojiAttachment srcEmojis;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<Spoiler> srcSpoilers;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final transient Lazy isAttachmentValid;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final transient Lazy attachJson;

    /* JADX INFO: compiled from: ReplyAttachment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/bubble/reply/ReplyAttachment$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/reply/ReplyAttachment;", "serializer", "()Lkotlinx/serialization/KSerializer;", "LRy0/b;", "json", "LRy0/b;", "a", "()LRy0/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a() {
            return ReplyAttachment.q;
        }

        public final KSerializer<ReplyAttachment> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    static {
        Mention.a aVar = Mention.a.a;
        p = new KSerializer[]{null, null, null, null, null, new f<>(aVar), new f<>(aVar), null, null, null, null, new f<>(Spoiler.a.a)};
        q = w.b((b) null, new Function1() { // from class: on.e
            public final Object invoke(Object obj) {
                return ReplyAttachment.D((Ry0.e) obj);
            }
        }, 1, (Object) null);
    }

    public ReplyAttachment() {
        this(0L, 0L, (String) null, 0, 0L, (List) null, (List) null, 0, false, (JsonObject) null, (EmojiAttachment) null, (List) null, 4095, (DefaultConstructorMarker) null);
    }

    public static final boolean B(ReplyAttachment replyAttachment) {
        return replyAttachment.z();
    }

    public static final Unit D(e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        kotlinx.serialization.modules.e eVar2 = new kotlinx.serialization.modules.e();
        eVar2.f(Reflection.c(Boolean.TYPE), Ho.a.a);
        eVar.n(eVar2.h());
        return Unit.a;
    }

    @JvmStatic
    public static final /* synthetic */ void I(ReplyAttachment self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = p;
        if (output.o(serialDesc, 0) || self.srcLogId != 0) {
            output.s(serialDesc, 0, self.srcLogId);
        }
        if (output.o(serialDesc, 1) || self.srcUserId != 0) {
            output.s(serialDesc, 1, self.srcUserId);
        }
        if (output.o(serialDesc, 2) || self.srcMessage != null) {
            output.z(serialDesc, 2, Y0.a, self.srcMessage);
        }
        if (output.o(serialDesc, 3) || self.srcType != 0) {
            output.l(serialDesc, 3, self.srcType);
        }
        if (output.o(serialDesc, 4) || self.srcLinkId != 0) {
            output.s(serialDesc, 4, self.srcLinkId);
        }
        if (output.o(serialDesc, 5) || self.srcMentions != null) {
            output.z(serialDesc, 5, pVarArr[5], self.srcMentions);
        }
        if (output.o(serialDesc, 6) || self.mentions != null) {
            output.z(serialDesc, 6, pVarArr[6], self.mentions);
        }
        if (output.o(serialDesc, 7) || self.attachType != 0) {
            output.l(serialDesc, 7, self.attachType);
        }
        if (output.o(serialDesc, 8) || self.attachOnly) {
            output.m(serialDesc, 8, self.attachOnly);
        }
        if (output.o(serialDesc, 9) || self.attachContent != null) {
            output.z(serialDesc, 9, E.a, self.attachContent);
        }
        if (output.o(serialDesc, 10) || self.srcEmojis != null) {
            output.z(serialDesc, 10, EmojiAttachment.a.a, self.srcEmojis);
        }
        if (!output.o(serialDesc, 11) && self.srcSpoilers == null) {
            return;
        }
        output.z(serialDesc, 11, pVarArr[11], self.srcSpoilers);
    }

    public static final JSONObject f(ReplyAttachment replyAttachment) {
        return new JSONObject(String.valueOf(replyAttachment.attachContent));
    }

    public static final boolean g(ReplyAttachment replyAttachment) {
        return replyAttachment.z();
    }

    public static final JSONObject j(ReplyAttachment replyAttachment) {
        return new JSONObject(String.valueOf(replyAttachment.attachContent));
    }

    public final boolean A() {
        return ((Boolean) this.isAttachmentValid.getValue()).booleanValue();
    }

    public final boolean C() {
        String str;
        return this.srcLogId >= 0 && this.srcUserId >= 0 && (str = this.srcMessage) != null && str.length() != 0;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final int getAttachType() {
        return this.attachType;
    }

    public final void F(boolean z) {
        this.attachOnly = z;
    }

    public final void G(c messageType, JSONObject attachment, boolean attachOnly) {
        JsonObject jsonObject;
        JsonObject jsonObject2;
        Map mapE;
        JsonElement jsonElement;
        Intrinsics.j(messageType, "messageType");
        Intrinsics.j(attachment, "attachment");
        this.attachType = messageType.getValue();
        this.attachOnly = attachOnly;
        b bVar = q;
        String string = attachment.toString();
        Intrinsics.i(string, "toString(...)");
        this.attachContent = k.o(bVar.h(string));
        if (this.attachType != c.AnimatedEmoticon.getValue() || (jsonObject = this.attachContent) == null || !jsonObject.containsKey("path") || (jsonObject2 = this.attachContent) == null || (mapE = kotlin.collections.w.E(jsonObject2)) == null || (jsonElement = (JsonElement) mapE.get("path")) == null) {
            return;
        }
        mapE.put("url", jsonElement);
        mapE.remove("path");
        this.attachContent = new JsonObject(mapE);
    }

    public final JSONObject H() throws JSONException {
        b bVar = q;
        bVar.a();
        return new JSONObject(bVar.b(INSTANCE.serializer(), this));
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final JsonObject getAttachContent() {
        return this.attachContent;
    }

    public final JSONObject l() {
        return (JSONObject) this.attachJson.getValue();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getAttachOnly() {
        return this.attachOnly;
    }

    public final String n() {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveP;
        String strA;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitiveP2;
        if (!z()) {
            return null;
        }
        JsonObject jsonObject = this.attachContent;
        String str = "";
        if (jsonObject != null && (!jsonObject.containsKey("path") ? !(!jsonObject.containsKey("url") || (jsonElement = (JsonElement) jsonObject.get("url")) == null || (jsonPrimitiveP = k.p(jsonElement)) == null || (strA = jsonPrimitiveP.a()) == null) : !((jsonElement2 = (JsonElement) jsonObject.get("path")) == null || (jsonPrimitiveP2 = k.p(jsonElement2)) == null || (strA = jsonPrimitiveP2.a()) == null))) {
            str = strA;
        }
        if (str.length() > 0) {
            return t.C().getLoader().g(str);
        }
        return null;
    }

    public final String o() {
        JSONObject jSONObjectL;
        if (z() && (jSONObjectL = l()) != null) {
            return jSONObjectL.optString("kid");
        }
        return null;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final EmojiAttachment getSrcEmojis() {
        return this.srcEmojis;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getSrcLogId() {
        return this.srcLogId;
    }

    public final List<Mention> r() {
        return this.srcMentions;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getSrcMessage() {
        return this.srcMessage;
    }

    public final List<Spoiler> t() {
        return this.srcSpoilers;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final int getSrcType() {
        return this.srcType;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final long getSrcUserId() {
        return this.srcUserId;
    }

    public final String w() {
        int i = this.attachType;
        if (i != c.AnimatedEmoticon.getValue() && i != c.Sticker.getValue() && i != c.AnimatedSticker.getValue() && i != c.AnimatedStickerEx.getValue() && i != c.Spritecon.getValue()) {
            return "";
        }
        return "(" + App.I.a().getString(2132020619) + ")";
    }

    public final boolean x() {
        if (!z()) {
            return false;
        }
        int i = this.attachType;
        return i == c.AnimatedEmoticon.getValue() || i == c.Sticker.getValue() || i == c.AnimatedSticker.getValue() || i == c.AnimatedStickerEx.getValue() || i == c.Spritecon.getValue();
    }

    public final boolean y() {
        List<EmojiInfo> listC;
        EmojiAttachment emojiAttachment = this.srcEmojis;
        return (emojiAttachment == null || (listC = emojiAttachment.c()) == null || !(listC.isEmpty() ^ true)) ? false : true;
    }

    public final boolean z() {
        JsonObject jsonObject = this.attachContent;
        if ((jsonObject != null ? jsonObject.size() : 0) <= 0) {
            return false;
        }
        int i = this.attachType;
        return i == c.AnimatedEmoticon.getValue() || i == c.Sticker.getValue() || i == c.AnimatedSticker.getValue() || i == c.AnimatedStickerEx.getValue() || i == c.Spritecon.getValue();
    }

    public /* synthetic */ ReplyAttachment(int i, long j, long j2, String str, int i2, long j3, List list, List list2, int i3, boolean z, JsonObject jsonObject, EmojiAttachment emojiAttachment, List list3, T0 t0) {
        if ((i & 1) == 0) {
            this.srcLogId = 0L;
        } else {
            this.srcLogId = j;
        }
        if ((i & 2) == 0) {
            this.srcUserId = 0L;
        } else {
            this.srcUserId = j2;
        }
        if ((i & 4) == 0) {
            this.srcMessage = null;
        } else {
            this.srcMessage = str;
        }
        if ((i & 8) == 0) {
            this.srcType = 0;
        } else {
            this.srcType = i2;
        }
        if ((i & 16) == 0) {
            this.srcLinkId = 0L;
        } else {
            this.srcLinkId = j3;
        }
        if ((i & 32) == 0) {
            this.srcMentions = null;
        } else {
            this.srcMentions = list;
        }
        if ((i & 64) == 0) {
            this.mentions = null;
        } else {
            this.mentions = list2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.attachType = 0;
        } else {
            this.attachType = i3;
        }
        if ((i & 256) == 0) {
            this.attachOnly = false;
        } else {
            this.attachOnly = z;
        }
        if ((i & 512) == 0) {
            this.attachContent = null;
        } else {
            this.attachContent = jsonObject;
        }
        if ((i & 1024) == 0) {
            this.srcEmojis = null;
        } else {
            this.srcEmojis = emojiAttachment;
        }
        if ((i & 2048) == 0) {
            this.srcSpoilers = null;
        } else {
            this.srcSpoilers = list3;
        }
        this.isAttachmentValid = LazyKt__LazyJVMKt.b(new Function0() { // from class: on.c
            public final Object invoke() {
                return Boolean.valueOf(ReplyAttachment.g(this.C));
            }
        });
        this.attachJson = LazyKt__LazyJVMKt.b(new Function0() { // from class: on.d
            public final Object invoke() {
                return ReplyAttachment.f(this.C);
            }
        });
    }

    public ReplyAttachment(long j, long j2, String str, int i, long j3, List<Mention> list, List<Mention> list2, int i2, boolean z, JsonObject jsonObject, EmojiAttachment emojiAttachment, List<Spoiler> list3) {
        this.srcLogId = j;
        this.srcUserId = j2;
        this.srcMessage = str;
        this.srcType = i;
        this.srcLinkId = j3;
        this.srcMentions = list;
        this.mentions = list2;
        this.attachType = i2;
        this.attachOnly = z;
        this.attachContent = jsonObject;
        this.srcEmojis = emojiAttachment;
        this.srcSpoilers = list3;
        this.isAttachmentValid = LazyKt__LazyJVMKt.b(new Function0() { // from class: on.a
            public final Object invoke() {
                return Boolean.valueOf(ReplyAttachment.B(this.C));
            }
        });
        this.attachJson = LazyKt__LazyJVMKt.b(new Function0() { // from class: on.b
            public final Object invoke() {
                return ReplyAttachment.j(this.C);
            }
        });
    }

    public /* synthetic */ ReplyAttachment(long j, long j2, String str, int i, long j3, List list, List list2, int i2, boolean z, JsonObject jsonObject, EmojiAttachment emojiAttachment, List list3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? 0 : i, (i3 & 16) == 0 ? j3 : 0L, (i3 & 32) != 0 ? null : list, (i3 & 64) != 0 ? null : list2, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? 0 : i2, (i3 & 256) == 0 ? z : false, (i3 & 512) != 0 ? null : jsonObject, (i3 & 1024) != 0 ? null : emojiAttachment, (i3 & 2048) != 0 ? null : list3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReplyAttachment(JSONObject jSONObject) {
        Intrinsics.j(jSONObject, "json");
        long jOptLong = jSONObject.optLong("src_logId");
        long jOptLong2 = jSONObject.optLong("src_userId");
        String strOptString = jSONObject.optString("src_message");
        int iOptInt = jSONObject.optInt("src_type");
        long jOptLong3 = jSONObject.optLong("src_linkId");
        String strOptString2 = jSONObject.optString("src_mentions", "");
        strOptString2 = strOptString2 == null || StringsKt__StringsKt.z0(strOptString2) ? null : strOptString2;
        List<Mention> listEmptyList = (strOptString2 == null || (listEmptyList = Ao.k.t(strOptString2)) == null) ? CollectionsKt.emptyList() : listEmptyList;
        String strOptString3 = jSONObject.optString("mentions", "");
        strOptString3 = strOptString3 == null || StringsKt__StringsKt.z0(strOptString3) ? null : strOptString3;
        List<Mention> listEmptyList2 = (strOptString3 == null || (listEmptyList2 = Ao.k.t(strOptString3)) == null) ? CollectionsKt.emptyList() : listEmptyList2;
        int iOptInt2 = jSONObject.optInt("attach_type", 0);
        boolean zOptBoolean = jSONObject.optBoolean("attach_only", false);
        String strOptString4 = jSONObject.optString("attach_content");
        strOptString4 = strOptString4 == null || StringsKt__StringsKt.z0(strOptString4) ? null : strOptString4;
        JsonObject jsonObjectO = strOptString4 != null ? k.o(q.h(strOptString4)) : null;
        EmojiAttachment emojiAttachmentR = Ao.k.r(jSONObject.optString("src_emojis", ""));
        String strOptString5 = jSONObject.optString("src_spoilers", "");
        Intrinsics.i(strOptString5, "optString(...)");
        this(jOptLong, jOptLong2, strOptString, iOptInt, jOptLong3, listEmptyList, listEmptyList2, iOptInt2, zOptBoolean, jsonObjectO, emojiAttachmentR, Ao.k.B(strOptString5));
    }
}
