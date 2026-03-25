package com.kakao.talk.chatbot;

import My0.l;
import My0.n;
import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.i0;
import Ry0.e;
import Ry0.f;
import Ry0.w;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.json.JSONObject;
import ry0.C2730t;

/* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@f(discriminator = "type")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0003\u0016\u0017\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0002\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "", "<init>", "()V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "d", "()J", "plusId", "Companion", "Mention", "Shortcut", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AiChatBotCommandAttachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy<KSerializer<Object>> a = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: Ko.a
        public final Object invoke() {
            return AiChatBotCommandAttachment.b();
        }
    });

    /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Companion;", "", "<init>", "()V", "", "jsonString", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "d", "(Ljava/lang/String;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "Lhp/t;", "chatRoom", "", "message", "", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "b", "(Lhp/t;Ljava/lang/CharSequence;Ljava/util/List;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "TYPE_MENTION", "Ljava/lang/String;", "TYPE_SHORTCUT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AiChatBotCommandAttachment c(Companion companion, C2730t c2730t, CharSequence charSequence, List list, int i, Object obj) {
            if ((i & 4) != 0) {
                list = null;
            }
            return companion.b(c2730t, charSequence, list);
        }

        public static final Unit e(e eVar) {
            Intrinsics.j(eVar, "$this$Json");
            eVar.j(true);
            return Unit.a;
        }

        public final AiChatBotCommandAttachment b(C2730t chatRoom, CharSequence message, List<com.kakao.talk.chat.mention.Mention> mentions) {
            Intrinsics.j(chatRoom, "chatRoom");
            Intrinsics.j(message, "message");
            return a.b(chatRoom, message, mentions);
        }

        public final AiChatBotCommandAttachment d(String jsonString) {
            Object objB;
            AiChatBotCommandAttachment aiChatBotCommandAttachment;
            Intrinsics.j(jsonString, "jsonString");
            try {
                Result.Companion companion = Result.D;
                String string = new JSONObject(jsonString).getString("type");
                Ry0.b bVarB = w.b((Ry0.b) null, new Function1() { // from class: Ko.b
                    public final Object invoke(Object obj) {
                        return AiChatBotCommandAttachment.Companion.e((e) obj);
                    }
                }, 1, (Object) null);
                if (Intrinsics.e(string, "shortcut")) {
                    bVarB.a();
                    aiChatBotCommandAttachment = (AiChatBotCommandAttachment) bVarB.c(Shortcut.INSTANCE.serializer(), jsonString);
                } else if (Intrinsics.e(string, "mention")) {
                    bVarB.a();
                    aiChatBotCommandAttachment = (AiChatBotCommandAttachment) bVarB.c(Mention.INSTANCE.serializer(), jsonString);
                } else {
                    aiChatBotCommandAttachment = null;
                }
                objB = Result.b(aiChatBotCommandAttachment);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            return (AiChatBotCommandAttachment) (Result.g(objB) ? null : objB);
        }

        public final /* synthetic */ KSerializer f() {
            return (KSerializer) AiChatBotCommandAttachment.a.getValue();
        }

        public final KSerializer<AiChatBotCommandAttachment> serializer() {
            return f();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
    @n("mention")
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "", "plusId", "", "index", "<init>", "(JI)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "b", "J", "d", "()J", "getPlusId$annotations", "()V", "c", "I", "f", "()I", "getIndex$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class Mention extends AiChatBotCommandAttachment {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long plusId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int index;

        /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention$Companion;", "", "<init>", "()V", "", "plusId", "", "index", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "a", "(JI)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention;", "serializer", "()Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AiChatBotCommandAttachment a(long plusId, int index) {
                return new Mention(plusId, index, null);
            }

            public final KSerializer<Mention> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chatbot/AiChatBotCommandAttachment.Mention.$serializer", "LQy0/N;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Mention;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Mention> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            /* JADX INFO: renamed from: com.kakao.talk.chatbot.AiChatBotCommandAttachment$Mention$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0229a implements f {
                public final /* synthetic */ String a;

                public C0229a(String str) {
                    Intrinsics.j(str, "discriminator");
                    this.a = str;
                }

                public final /* synthetic */ Class annotationType() {
                    return f.class;
                }

                public final /* synthetic */ String discriminator() {
                    return this.a;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof f) && Intrinsics.e(discriminator(), ((f) obj).discriminator());
                }

                public final int hashCode() {
                    return this.a.hashCode() ^ 707790692;
                }

                public final String toString() {
                    return "@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=" + this.a + ")";
                }
            }

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("mention", aVar, 2);
                j0.p("plusId", false);
                j0.p("index", false);
                j0.x(new C0229a("type"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Mention deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                int i;
                long j;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    long jD = cVarB.d(serialDescriptor, 0);
                    iE = cVarB.e(serialDescriptor, 1);
                    i = 3;
                    j = jD;
                } else {
                    boolean z = true;
                    iE = 0;
                    long jD2 = 0;
                    int i2 = 0;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            jD2 = cVarB.d(serialDescriptor, 0);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            iE = cVarB.e(serialDescriptor, 1);
                            i2 |= 2;
                        }
                    }
                    i = i2;
                    j = jD2;
                }
                int i3 = iE;
                cVarB.c(serialDescriptor);
                return new Mention(i, j, i3, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Mention value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Mention.g(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{i0.a, X.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public /* synthetic */ Mention(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, i);
        }

        @JvmStatic
        public static final /* synthetic */ void g(Mention self, d output, SerialDescriptor serialDesc) {
            AiChatBotCommandAttachment.e(self, output, serialDesc);
            output.s(serialDesc, 0, self.getPlusId());
            output.l(serialDesc, 1, self.index);
        }

        @Override // com.kakao.talk.chatbot.AiChatBotCommandAttachment
        /* JADX INFO: renamed from: d, reason: from getter */
        public long getPlusId() {
            return this.plusId;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Mention(int i, long j, int i2, T0 t0) {
            super(i, t0);
            if (3 != (i & 3)) {
                E0.b(i, 3, a.a.getDescriptor());
            }
            this.plusId = j;
            this.index = i2;
        }

        public Mention(long j, int i) {
            super(null);
            this.plusId = j;
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
    @n("shortcut")
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "", "plusId", "", "len", "<init>", "(JI)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "b", "J", "d", "()J", "getPlusId$annotations", "()V", "c", "I", "f", "()I", "getLen$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class Shortcut extends AiChatBotCommandAttachment {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long plusId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int len;

        /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut$Companion;", "", "<init>", "()V", "", "plusId", "", "len", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "a", "(JI)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "serializer", "()Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AiChatBotCommandAttachment a(long plusId, int len) {
                return new Shortcut(plusId, len);
            }

            public final KSerializer<Shortcut> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chatbot/AiChatBotCommandAttachment.Shortcut.$serializer", "LQy0/N;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Shortcut> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("shortcut", aVar, 2);
                j0.p("plusId", false);
                j0.p("len", false);
                j0.x(new Mention.a.C0229a("type"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Shortcut deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                int i;
                long j;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    long jD = cVarB.d(serialDescriptor, 0);
                    iE = cVarB.e(serialDescriptor, 1);
                    i = 3;
                    j = jD;
                } else {
                    boolean z = true;
                    iE = 0;
                    long jD2 = 0;
                    int i2 = 0;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            jD2 = cVarB.d(serialDescriptor, 0);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            iE = cVarB.e(serialDescriptor, 1);
                            i2 |= 2;
                        }
                    }
                    i = i2;
                    j = jD2;
                }
                int i3 = iE;
                cVarB.c(serialDescriptor);
                return new Shortcut(i, j, i3, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Shortcut value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Shortcut.g(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{i0.a, X.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Shortcut(int i, long j, int i2, T0 t0) {
            super(i, t0);
            if (3 != (i & 3)) {
                E0.b(i, 3, a.a.getDescriptor());
            }
            this.plusId = j;
            this.len = i2;
        }

        @JvmStatic
        public static final /* synthetic */ void g(Shortcut self, d output, SerialDescriptor serialDesc) {
            AiChatBotCommandAttachment.e(self, output, serialDesc);
            output.s(serialDesc, 0, self.getPlusId());
            output.l(serialDesc, 1, self.len);
        }

        @Override // com.kakao.talk.chatbot.AiChatBotCommandAttachment
        /* JADX INFO: renamed from: d, reason: from getter */
        public long getPlusId() {
            return this.plusId;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLen() {
            return this.len;
        }

        public Shortcut(long j, int i) {
            super(null);
            this.plusId = j;
            this.len = i;
        }
    }

    public /* synthetic */ AiChatBotCommandAttachment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ KSerializer b() {
        return new l("com.kakao.talk.chatbot.AiChatBotCommandAttachment", Reflection.c(AiChatBotCommandAttachment.class), new KClass[]{Reflection.c(Mention.class), Reflection.c(Shortcut.class)}, new KSerializer[]{Mention.a.a, Shortcut.a.a}, new Annotation[]{new Mention.a.C0229a("type")});
    }

    /* JADX INFO: renamed from: d */
    public abstract long getPlusId();

    public AiChatBotCommandAttachment() {
    }

    public /* synthetic */ AiChatBotCommandAttachment(int i, T0 t0) {
    }

    @JvmStatic
    public static final /* synthetic */ void e(AiChatBotCommandAttachment self, d output, SerialDescriptor serialDesc) {
    }
}
