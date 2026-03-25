package com.kakao.talk.chat;

import Ho.b;
import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.f;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: ChatMessage.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002='B_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010Bi\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010,\u001a\u0004\b/\u00100R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010.\u0012\u0004\b4\u0010,\u001a\u0004\b3\u00100R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00105\u0012\u0004\b7\u0010,\u001a\u0004\b-\u00106R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00108\u0012\u0004\b:\u0010,\u001a\u0004\b2\u00109R(\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010.\u0012\u0004\b<\u0010,\u001a\u0004\b;\u00100¨\u0006>"}, d2 = {"Lcom/kakao/talk/chat/ChatMessage;", "", "", "message", "", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "emojiInfo", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "aiChatbotShortcutInfo", "Lcom/kakao/talk/chat/mention/AllMention;", "allMention", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;Ljava/util/List;Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;Lcom/kakao/talk/chat/mention/AllMention;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/CharSequence;Ljava/util/List;Ljava/util/List;Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;Lcom/kakao/talk/chat/mention/AllMention;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/chat/ChatMessage;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/CharSequence;", "f", "()Ljava/lang/CharSequence;", "getMessage$annotations", "()V", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", "getMentions$annotations", "c", "d", "getEmojiInfo$annotations", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "()Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "getAiChatbotShortcutInfo$annotations", "Lcom/kakao/talk/chat/mention/AllMention;", "()Lcom/kakao/talk/chat/mention/AllMention;", "getAllMention$annotations", "g", "getSpoilers$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h = {null, new f<>(Mention.a.a), new f<>(EmojiInfo.a.a), null, null, new f<>(Spoiler.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final CharSequence message;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<Mention> mentions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<EmojiInfo> emojiInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final AiChatBotCommandAttachment.Shortcut aiChatbotShortcutInfo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final AllMention allMention;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Spoiler> spoilers;

    /* JADX INFO: compiled from: ChatMessage.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/talk/chat/ChatMessage$Companion;", "", "<init>", "()V", "ALL_MENTION", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chat/ChatMessage;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ChatMessage> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ChatMessage.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chat/ChatMessage.$serializer", "LQy0/N;", "Lcom/kakao/talk/chat/ChatMessage;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chat/ChatMessage;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chat/ChatMessage;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatMessage> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.chat.ChatMessage", aVar, 6);
            j0.p("message", false);
            j0.p("mentions", true);
            j0.p("items", true);
            j0.p("ai_chatbot_shortcut_info", true);
            j0.p("all_mention", true);
            j0.p("spoilers", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatMessage deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            CharSequence charSequence;
            List list;
            List list2;
            AiChatBotCommandAttachment.Shortcut shortcut;
            AllMention allMention;
            List list3;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = ChatMessage.h;
            int i2 = 3;
            CharSequence charSequence2 = null;
            if (cVarB.i()) {
                CharSequence charSequence3 = (CharSequence) cVarB.s(serialDescriptor, 0, b.a, (Object) null);
                List list4 = (List) cVarB.y(serialDescriptor, 1, cVarArr[1], (Object) null);
                List list5 = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], (Object) null);
                AiChatBotCommandAttachment.Shortcut shortcut2 = (AiChatBotCommandAttachment.Shortcut) cVarB.y(serialDescriptor, 3, AiChatBotCommandAttachment.Shortcut.a.a, (Object) null);
                AllMention allMention2 = (AllMention) cVarB.y(serialDescriptor, 4, AllMention.a.a, (Object) null);
                list3 = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], (Object) null);
                charSequence = charSequence3;
                shortcut = shortcut2;
                allMention = allMention2;
                i = 63;
                list2 = list5;
                list = list4;
            } else {
                boolean z = true;
                int i3 = 0;
                List list6 = null;
                List list7 = null;
                AiChatBotCommandAttachment.Shortcut shortcut3 = null;
                AllMention allMention3 = null;
                List list8 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 3;
                            break;
                        case 0:
                            charSequence2 = (CharSequence) cVarB.s(serialDescriptor, 0, b.a, charSequence2);
                            i3 |= 1;
                            i2 = 3;
                            break;
                        case 1:
                            list6 = (List) cVarB.y(serialDescriptor, 1, cVarArr[1], list6);
                            i3 |= 2;
                            break;
                        case 2:
                            list7 = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], list7);
                            i3 |= 4;
                            break;
                        case 3:
                            shortcut3 = (AiChatBotCommandAttachment.Shortcut) cVarB.y(serialDescriptor, i2, AiChatBotCommandAttachment.Shortcut.a.a, shortcut3);
                            i3 |= 8;
                            break;
                        case 4:
                            allMention3 = (AllMention) cVarB.y(serialDescriptor, 4, AllMention.a.a, allMention3);
                            i3 |= 16;
                            break;
                        case 5:
                            list8 = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], list8);
                            i3 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i3;
                charSequence = charSequence2;
                list = list6;
                list2 = list7;
                shortcut = shortcut3;
                allMention = allMention3;
                list3 = list8;
            }
            cVarB.c(serialDescriptor);
            return new ChatMessage(i, charSequence, list, list2, shortcut, allMention, list3, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatMessage value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ChatMessage.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = ChatMessage.h;
            return new KSerializer[]{b.a, Ny0.a.u(kSerializerArr[1]), Ny0.a.u(kSerializerArr[2]), Ny0.a.u(AiChatBotCommandAttachment.Shortcut.a.a), Ny0.a.u(AllMention.a.a), Ny0.a.u(kSerializerArr[5])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ChatMessage(int i, CharSequence charSequence, List list, List list2, AiChatBotCommandAttachment.Shortcut shortcut, AllMention allMention, List list3, T0 t0) {
        if (1 != (i & 1)) {
            E0.b(i, 1, a.a.getDescriptor());
        }
        this.message = charSequence;
        if ((i & 2) == 0) {
            this.mentions = null;
        } else {
            this.mentions = list;
        }
        if ((i & 4) == 0) {
            this.emojiInfo = null;
        } else {
            this.emojiInfo = list2;
        }
        if ((i & 8) == 0) {
            this.aiChatbotShortcutInfo = null;
        } else {
            this.aiChatbotShortcutInfo = shortcut;
        }
        if ((i & 16) == 0) {
            this.allMention = null;
        } else {
            this.allMention = allMention;
        }
        if ((i & 32) == 0) {
            this.spoilers = null;
        } else {
            this.spoilers = list3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void h(ChatMessage self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = h;
        output.B(serialDesc, 0, b.a, self.message);
        if (output.o(serialDesc, 1) || self.mentions != null) {
            output.z(serialDesc, 1, pVarArr[1], self.mentions);
        }
        if (output.o(serialDesc, 2) || self.emojiInfo != null) {
            output.z(serialDesc, 2, pVarArr[2], self.emojiInfo);
        }
        if (output.o(serialDesc, 3) || self.aiChatbotShortcutInfo != null) {
            output.z(serialDesc, 3, AiChatBotCommandAttachment.Shortcut.a.a, self.aiChatbotShortcutInfo);
        }
        if (output.o(serialDesc, 4) || self.allMention != null) {
            output.z(serialDesc, 4, AllMention.a.a, self.allMention);
        }
        if (!output.o(serialDesc, 5) && self.spoilers == null) {
            return;
        }
        output.z(serialDesc, 5, pVarArr[5], self.spoilers);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AiChatBotCommandAttachment.Shortcut getAiChatbotShortcutInfo() {
        return this.aiChatbotShortcutInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AllMention getAllMention() {
        return this.allMention;
    }

    public final List<EmojiInfo> d() {
        return this.emojiInfo;
    }

    public final List<Mention> e() {
        return this.mentions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessage)) {
            return false;
        }
        ChatMessage chatMessage = (ChatMessage) other;
        return Intrinsics.e(this.message, chatMessage.message) && Intrinsics.e(this.mentions, chatMessage.mentions) && Intrinsics.e(this.emojiInfo, chatMessage.emojiInfo) && Intrinsics.e(this.aiChatbotShortcutInfo, chatMessage.aiChatbotShortcutInfo) && Intrinsics.e(this.allMention, chatMessage.allMention) && Intrinsics.e(this.spoilers, chatMessage.spoilers);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CharSequence getMessage() {
        return this.message;
    }

    public final List<Spoiler> g() {
        return this.spoilers;
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        List<Mention> list = this.mentions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<EmojiInfo> list2 = this.emojiInfo;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        AiChatBotCommandAttachment.Shortcut shortcut = this.aiChatbotShortcutInfo;
        int iHashCode4 = (iHashCode3 + (shortcut == null ? 0 : shortcut.hashCode())) * 31;
        AllMention allMention = this.allMention;
        int iHashCode5 = (iHashCode4 + (allMention == null ? 0 : allMention.hashCode())) * 31;
        List<Spoiler> list3 = this.spoilers;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        CharSequence charSequence = this.message;
        return "ChatMessage(message=" + ((Object) charSequence) + ", mentions=" + this.mentions + ", emojiInfo=" + this.emojiInfo + ", aiChatbotShortcutInfo=" + this.aiChatbotShortcutInfo + ", allMention=" + this.allMention + ", spoilers=" + this.spoilers + ")";
    }

    @JvmOverloads
    public ChatMessage(CharSequence charSequence, List<Mention> list, List<EmojiInfo> list2, AiChatBotCommandAttachment.Shortcut shortcut, AllMention allMention, List<Spoiler> list3) {
        Intrinsics.j(charSequence, "message");
        this.message = charSequence;
        this.mentions = list;
        this.emojiInfo = list2;
        this.aiChatbotShortcutInfo = shortcut;
        this.allMention = allMention;
        this.spoilers = list3;
    }

    public /* synthetic */ ChatMessage(CharSequence charSequence, List list, List list2, AiChatBotCommandAttachment.Shortcut shortcut, AllMention allMention, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : shortcut, (i & 16) != 0 ? null : allMention, (i & 32) != 0 ? null : list3);
    }
}
