package com.kakao.talk.chatroom;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.f;
import Qy0.i0;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.db.model.PostObject;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: ChatLastMessageAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002'=BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u000f\u0010\u0010Bg\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010,\u001a\u0004\b/\u00100R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010.\u0012\u0004\b4\u0010,\u001a\u0004\b3\u00100R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00105\u0012\u0004\b7\u0010,\u001a\u0004\b2\u00106R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00108\u0012\u0004\b:\u0010,\u001a\u0004\b-\u00109R&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010.\u0012\u0004\b<\u0010,\u001a\u0004\b;\u00100¨\u0006>"}, d2 = {"Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "", "", "userId", "", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "Lcom/kakao/talk/db/model/PostObject;", "postObjects", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "emojiAttachment", "Lcom/kakao/talk/chat/mention/AllMention;", "allMention", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "<init>", "(JLjava/util/List;Ljava/util/List;Lcom/kakao/talk/chat/emoji/EmojiAttachment;Lcom/kakao/talk/chat/mention/AllMention;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/util/List;Ljava/util/List;Lcom/kakao/talk/chat/emoji/EmojiAttachment;Lcom/kakao/talk/chat/mention/AllMention;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getUserId", "()J", "getUserId$annotations", "()V", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "getMentions$annotations", "c", "e", "getPostObjects$annotations", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "()Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "getEmojiAttachment$annotations", "Lcom/kakao/talk/chat/mention/AllMention;", "()Lcom/kakao/talk/chat/mention/AllMention;", "getAllMention$annotations", "f", "getSpoilers$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatLastMessageAttachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h = {null, new f<>(Mention.a.a), new f<>(PostObject.INSTANCE.serializer()), null, null, new f<>(Spoiler.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<Mention> mentions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<PostObject> postObjects;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final EmojiAttachment emojiAttachment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final AllMention allMention;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Spoiler> spoilers;

    /* JADX INFO: compiled from: ChatLastMessageAttachment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chatroom/ChatLastMessageAttachment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatLastMessageAttachment> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ChatLastMessageAttachment.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chatroom/ChatLastMessageAttachment.$serializer", "LQy0/N;", "Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chatroom/ChatLastMessageAttachment;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatLastMessageAttachment> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.chatroom.ChatLastMessageAttachment", aVar, 6);
            j0.p("user_id", false);
            j0.p("mentions", true);
            j0.p("post_objects", true);
            j0.p("emojis", true);
            j0.p("all_mention", true);
            j0.p("spoilers", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatLastMessageAttachment deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            List list;
            List list2;
            EmojiAttachment emojiAttachment;
            AllMention allMention;
            List list3;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = ChatLastMessageAttachment.h;
            List list4 = null;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                List list5 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                List list6 = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], (Object) null);
                EmojiAttachment emojiAttachment2 = (EmojiAttachment) cVarB.y(serialDescriptor, 3, EmojiAttachment.a.a, (Object) null);
                AllMention allMention2 = (AllMention) cVarB.y(serialDescriptor, 4, AllMention.a.a, (Object) null);
                list3 = (List) cVarB.s(serialDescriptor, 5, cVarArr[5], (Object) null);
                list = list5;
                emojiAttachment = emojiAttachment2;
                allMention = allMention2;
                i = 63;
                list2 = list6;
                j = jD;
            } else {
                boolean z = true;
                int i2 = 0;
                AllMention allMention3 = null;
                List list7 = null;
                long jD2 = 0;
                List list8 = null;
                EmojiAttachment emojiAttachment3 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            jD2 = cVarB.d(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            list4 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list4);
                            i2 |= 2;
                            break;
                        case 2:
                            list8 = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], list8);
                            i2 |= 4;
                            break;
                        case 3:
                            emojiAttachment3 = (EmojiAttachment) cVarB.y(serialDescriptor, 3, EmojiAttachment.a.a, emojiAttachment3);
                            i2 |= 8;
                            break;
                        case 4:
                            allMention3 = (AllMention) cVarB.y(serialDescriptor, 4, AllMention.a.a, allMention3);
                            i2 |= 16;
                            break;
                        case 5:
                            list7 = (List) cVarB.s(serialDescriptor, 5, cVarArr[5], list7);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i2;
                list = list4;
                list2 = list8;
                emojiAttachment = emojiAttachment3;
                allMention = allMention3;
                list3 = list7;
                j = jD2;
            }
            cVarB.c(serialDescriptor);
            return new ChatLastMessageAttachment(i, j, list, list2, emojiAttachment, allMention, list3, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatLastMessageAttachment value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ChatLastMessageAttachment.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = ChatLastMessageAttachment.h;
            return new KSerializer[]{i0.a, kSerializerArr[1], kSerializerArr[2], Ny0.a.u(EmojiAttachment.a.a), Ny0.a.u(AllMention.a.a), kSerializerArr[5]};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ChatLastMessageAttachment(int i, long j, List list, List list2, EmojiAttachment emojiAttachment, AllMention allMention, List list3, T0 t0) {
        if (1 != (i & 1)) {
            E0.b(i, 1, a.a.getDescriptor());
        }
        this.userId = j;
        if ((i & 2) == 0) {
            this.mentions = CollectionsKt.emptyList();
        } else {
            this.mentions = list;
        }
        if ((i & 4) == 0) {
            this.postObjects = CollectionsKt.emptyList();
        } else {
            this.postObjects = list2;
        }
        if ((i & 8) == 0) {
            this.emojiAttachment = new EmojiAttachment(0, 0, (List) null, 7, (DefaultConstructorMarker) null);
        } else {
            this.emojiAttachment = emojiAttachment;
        }
        if ((i & 16) == 0) {
            this.allMention = null;
        } else {
            this.allMention = allMention;
        }
        if ((i & 32) == 0) {
            this.spoilers = CollectionsKt.emptyList();
        } else {
            this.spoilers = list3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void g(ChatLastMessageAttachment self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = h;
        output.s(serialDesc, 0, self.userId);
        if (output.o(serialDesc, 1) || !Intrinsics.e(self.mentions, CollectionsKt.emptyList())) {
            output.B(serialDesc, 1, pVarArr[1], self.mentions);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.postObjects, CollectionsKt.emptyList())) {
            output.B(serialDesc, 2, pVarArr[2], self.postObjects);
        }
        if (output.o(serialDesc, 3) || !Intrinsics.e(self.emojiAttachment, new EmojiAttachment(0, 0, (List) null, 7, (DefaultConstructorMarker) null))) {
            output.z(serialDesc, 3, EmojiAttachment.a.a, self.emojiAttachment);
        }
        if (output.o(serialDesc, 4) || self.allMention != null) {
            output.z(serialDesc, 4, AllMention.a.a, self.allMention);
        }
        if (!output.o(serialDesc, 5) && Intrinsics.e(self.spoilers, CollectionsKt.emptyList())) {
            return;
        }
        output.B(serialDesc, 5, pVarArr[5], self.spoilers);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AllMention getAllMention() {
        return this.allMention;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EmojiAttachment getEmojiAttachment() {
        return this.emojiAttachment;
    }

    public final List<Mention> d() {
        return this.mentions;
    }

    public final List<PostObject> e() {
        return this.postObjects;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLastMessageAttachment)) {
            return false;
        }
        ChatLastMessageAttachment chatLastMessageAttachment = (ChatLastMessageAttachment) other;
        return this.userId == chatLastMessageAttachment.userId && Intrinsics.e(this.mentions, chatLastMessageAttachment.mentions) && Intrinsics.e(this.postObjects, chatLastMessageAttachment.postObjects) && Intrinsics.e(this.emojiAttachment, chatLastMessageAttachment.emojiAttachment) && Intrinsics.e(this.allMention, chatLastMessageAttachment.allMention) && Intrinsics.e(this.spoilers, chatLastMessageAttachment.spoilers);
    }

    public final List<Spoiler> f() {
        return this.spoilers;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.userId) * 31) + this.mentions.hashCode()) * 31) + this.postObjects.hashCode()) * 31;
        EmojiAttachment emojiAttachment = this.emojiAttachment;
        int iHashCode2 = (iHashCode + (emojiAttachment == null ? 0 : emojiAttachment.hashCode())) * 31;
        AllMention allMention = this.allMention;
        return ((iHashCode2 + (allMention != null ? allMention.hashCode() : 0)) * 31) + this.spoilers.hashCode();
    }

    public String toString() {
        return "ChatLastMessageAttachment(userId=" + this.userId + ", mentions=" + this.mentions + ", postObjects=" + this.postObjects + ", emojiAttachment=" + this.emojiAttachment + ", allMention=" + this.allMention + ", spoilers=" + this.spoilers + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatLastMessageAttachment(long j, List<Mention> list, List<? extends PostObject> list2, EmojiAttachment emojiAttachment, AllMention allMention, List<Spoiler> list3) {
        Intrinsics.j(list, "mentions");
        Intrinsics.j(list2, "postObjects");
        Intrinsics.j(list3, "spoilers");
        this.userId = j;
        this.mentions = list;
        this.postObjects = list2;
        this.emojiAttachment = emojiAttachment;
        this.allMention = allMention;
        this.spoilers = list3;
    }
}
