package com.kakao.talk.db.model;

import My0.n;
import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i;
import Qy0.i0;
import Ry0.b;
import Ry0.e;
import Ry0.f;
import Ry0.w;
import com.kakao.talk.application.App;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.db.model.PostObject;
import com.kakao.talk.moim.model.Emoticon;
import com.kakao.talk.moim.model.PostContent;
import fO.f;
import fO.l;
import iq.EnumC2825b;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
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
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C2546g;
import ry0.C2548i;
import ry0.C2550k;
import ry0.C2551l;
import ry0.C2621S0;
import ry0.C2730t;

/* JADX INFO: compiled from: PostObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@f(discriminator = "t")
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001c2\u00020\u0001:\u0011\u001d\u001e\u001f !\"#$%&'()*+,\u001cB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\r-./0123456789¨\u0006:"}, d2 = {"Lcom/kakao/talk/db/model/PostObject;", "", "<init>", "()V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/db/model/PostObject;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()I", "type", "", "f", "()Z", "isUnknown", "", "d", "()Ljava/lang/String;", "contentMessage", "Companion", "Text", "Button", "Header", "Sticon", "Image", "Video", "File", "Schedule", "Polls", "PollDetail", "Poll", "QuizDetail", "Quiz", "Scrap", "Unknown", "User", "Lcom/kakao/talk/db/model/PostObject$Button;", "Lcom/kakao/talk/db/model/PostObject$File;", "Lcom/kakao/talk/db/model/PostObject$Header;", "Lcom/kakao/talk/db/model/PostObject$Image;", "Lcom/kakao/talk/db/model/PostObject$Poll;", "Lcom/kakao/talk/db/model/PostObject$Polls;", "Lcom/kakao/talk/db/model/PostObject$Quiz;", "Lcom/kakao/talk/db/model/PostObject$Schedule;", "Lcom/kakao/talk/db/model/PostObject$Scrap;", "Lcom/kakao/talk/db/model/PostObject$Sticon;", "Lcom/kakao/talk/db/model/PostObject$Text;", "Lcom/kakao/talk/db/model/PostObject$Unknown;", "Lcom/kakao/talk/db/model/PostObject$Video;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PostObject {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy<KSerializer<Object>> a = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: gs.m
        public final Object invoke() {
            return PostObject.b();
        }
    });

    /* JADX INFO: compiled from: PostObject.kt */
    @n("2")
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002./B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u001aR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010 \u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010#\u001a\u0004\b)\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Button;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "subtype", "", "url", "<init>", "(IILjava/lang/String;)V", "seen0", "", "isUnknown", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;ZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "j", "(Lcom/kakao/talk/db/model/PostObject$Button;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "h", "getSubtype$annotations", "d", "Ljava/lang/String;", "i", "getUrl$annotations", "Z", "f", "()Z", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Button extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int subtype;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean isUnknown;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Button$Companion;", "", "<init>", "()V", "SUBTYPE_VIEW_TEXT", "", "SUBTYPE_VIEW_SCHEDULE", "SUBTYPE_RSVP_RESPONSE", "SUBTYPE_VIEW_POLL", "SUBTYPE_VIEW_CLOSED_POLL", "SUBTYPE_VIEW_QUIZ", "SUBTYPE_VIEW_CLOSED_QUIZ", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Button;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Button> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Button.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Button;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Button;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Button;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Button> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("2", aVar, 3);
                j0.p("st", true);
                j0.p("url", true);
                j0.p("isUnknown", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Button deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                boolean zC;
                int i;
                String str;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    String str2 = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                    zC = cVarB.C(serialDescriptor, 2);
                    str = str2;
                    i = 7;
                } else {
                    boolean z = true;
                    iE = 0;
                    int i2 = 0;
                    String str3 = null;
                    boolean zC2 = false;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            iE = cVarB.e(serialDescriptor, 0);
                            i2 |= 1;
                        } else if (iU == 1) {
                            str3 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str3);
                            i2 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            zC2 = cVarB.C(serialDescriptor, 2);
                            i2 |= 4;
                        }
                    }
                    zC = zC2;
                    i = i2;
                    str = str3;
                }
                int i3 = iE;
                cVarB.c(serialDescriptor);
                return new Button(i, i3, str, zC, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Button value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Button.j(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{X.a, Ny0.a.u(Y0.a), i.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Button() {
            this(0, 0, (String) null, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void j(Button self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            boolean z = false;
            if (output.o(serialDesc, 0) || self.subtype != 0) {
                output.l(serialDesc, 0, self.subtype);
            }
            if (output.o(serialDesc, 1) || self.url != null) {
                output.z(serialDesc, 1, Y0.a, self.url);
            }
            if (!output.o(serialDesc, 2)) {
                boolean isUnknown = self.getIsUnknown();
                switch (self.subtype) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        break;
                    default:
                        z = true;
                        break;
                }
                if (isUnknown == z) {
                    return;
                }
            }
            output.m(serialDesc, 2, self.getIsUnknown());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return this.type == button.type && this.subtype == button.subtype && Intrinsics.e(this.url, button.url);
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getIsUnknown() {
            return this.isUnknown;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getSubtype() {
            return this.subtype;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.subtype)) * 31;
            String str = this.url;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public String toString() {
            return "Button(type=" + this.type + ", subtype=" + this.subtype + ", url=" + this.url + ")";
        }

        public /* synthetic */ Button(int i, int i2, String str, boolean z, T0 t0) {
            super(i, t0);
            this.type = 2;
            boolean z2 = false;
            if ((i & 1) == 0) {
                this.subtype = 0;
            } else {
                this.subtype = i2;
            }
            if ((i & 2) == 0) {
                this.url = null;
            } else {
                this.url = str;
            }
            if ((i & 4) != 0) {
                this.isUnknown = z;
                return;
            }
            switch (this.subtype) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    break;
                default:
                    z2 = true;
                    break;
            }
            this.isUnknown = z2;
        }

        public /* synthetic */ Button(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 2 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : str);
        }

        public Button(int i, int i2, String str) {
            boolean z;
            super(null);
            this.type = i;
            this.subtype = i2;
            this.url = str;
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    z = false;
                    break;
                default:
                    z = true;
                    break;
            }
            this.isUnknown = z;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010*\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010 R\u0014\u0010+\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010 R\u0014\u0010,\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010 ¨\u0006-"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Companion;", "", "<init>", "()V", "Lhp/t;", "chat", "", "Lcom/kakao/talk/db/model/PostObject;", "postObjects", "", "d", "(Lhp/t;Ljava/util/List;)Ljava/lang/CharSequence;", "", "f", "(Ljava/util/List;)Z", "", "e", "(Ljava/util/List;)Ljava/lang/String;", "b", "Lorg/json/JSONArray;", "array", "h", "(Lorg/json/JSONArray;)Ljava/util/List;", "Lorg/json/JSONObject;", "jsonObject", "g", "(Lorg/json/JSONObject;)Lcom/kakao/talk/db/model/PostObject;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "OBJECT_TYPE_UNKNOWN", "I", "OBJECT_TYPE_TEXT", "OBJECT_TYPE_BUTTON", "OBJECT_TYPE_HEADER", "OBJECT_TYPE_STICON", "OBJECT_TYPE_IMAGE", "OBJECT_TYPE_VIDEO", "OBJECT_TYPE_FILE", "OBJECT_TYPE_SCHEDULE", "OBJECT_TYPE_POLL", "OBJECT_TYPE_SCRAP", "OBJECT_TYPE_POLLS", "OBJECT_TYPE_QUIZ", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit i(e eVar) {
            Intrinsics.j(eVar, "$this$Json");
            eVar.j(true);
            eVar.h(true);
            return Unit.a;
        }

        public final String b(List<? extends PostObject> postObjects) {
            CharSequence charSequenceF;
            Intrinsics.j(postObjects, "postObjects");
            StringBuilder sb = new StringBuilder();
            int size = postObjects.size();
            for (int i = 0; i < size; i++) {
                int type = postObjects.get(i).getType();
                if (type == 1) {
                    PostObject postObject = postObjects.get(i);
                    Intrinsics.h(postObject, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Text");
                    sb.append(((Text) postObject).getContent());
                } else if (type == 12) {
                    PostObject postObject2 = postObjects.get(i);
                    Intrinsics.h(postObject2, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Quiz");
                    QuizDetail quizDetail = (QuizDetail) CollectionsKt.first(((Quiz) postObject2).i());
                    sb.append(quizDetail.getTitle());
                    for (Quiz.Item item : quizDetail.c()) {
                        sb.append(" ");
                        sb.append(item.getTitle());
                    }
                } else if (type == 7) {
                    PostObject postObject3 = postObjects.get(i);
                    Intrinsics.h(postObject3, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.File");
                    sb.append(((File) postObject3).getTitle());
                } else if (type == 8) {
                    PostObject postObject4 = postObjects.get(i);
                    Intrinsics.h(postObject4, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Schedule");
                    Schedule schedule = (Schedule) postObject4;
                    sb.append(schedule.getTitle());
                    sb.append(" ");
                    if (schedule.getAllDay()) {
                        f.a aVar = fO.f.a;
                        App appA = App.I.a();
                        Date startAt = schedule.getStartAt();
                        Intrinsics.g(startAt);
                        charSequenceF = aVar.c(appA, startAt);
                    } else {
                        f.a aVar2 = fO.f.a;
                        App appA2 = App.I.a();
                        Date startAt2 = schedule.getStartAt();
                        Intrinsics.g(startAt2);
                        charSequenceF = aVar2.f(appA2, startAt2);
                    }
                    sb.append(charSequenceF);
                    if (schedule.getEndAt() != null) {
                        sb.append(" ");
                        sb.append(schedule.getAllDay() ? fO.f.a.c(App.I.a(), schedule.getEndAt()) : fO.f.a.f(App.I.a(), schedule.getEndAt()));
                    }
                    if (schedule.getLocation() != null) {
                        sb.append(" ");
                        sb.append(schedule.getLocation());
                    }
                } else if (type == 9) {
                    PostObject postObject5 = postObjects.get(i);
                    Intrinsics.h(postObject5, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Poll");
                    Poll poll = (Poll) postObject5;
                    sb.append(poll.getTitle());
                    for (Poll.Item item2 : poll.j()) {
                        sb.append(" ");
                        sb.append(item2.getTitle());
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.i(string, "toString(...)");
            return string;
        }

        public final /* synthetic */ KSerializer c() {
            return (KSerializer) PostObject.a.getValue();
        }

        public final CharSequence d(C2730t chat, List<? extends PostObject> postObjects) {
            Intrinsics.j(postObjects, "postObjects");
            int size = postObjects.size();
            for (int i = 0; i < size; i++) {
                if (postObjects.get(i).getType() == 1) {
                    PostObject postObject = postObjects.get(i);
                    Intrinsics.h(postObject, "null cannot be cast to non-null type com.kakao.talk.db.model.PostObject.Text");
                    Text text = (Text) postObject;
                    return !text.i().isEmpty() ? PostContent.a.i(text.i(), new NN.c(1.0f, false, new l(chat))) : text.getContent();
                }
            }
            return null;
        }

        public final String e(List<? extends PostObject> postObjects) {
            Intrinsics.j(postObjects, "postObjects");
            ArrayList arrayList = new ArrayList();
            arrayList.add(10);
            arrayList.add(4);
            arrayList.add(5);
            arrayList.add(6);
            arrayList.add(7);
            arrayList.add(8);
            arrayList.add(9);
            arrayList.add(12);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                for (PostObject postObject : postObjects) {
                    if (iIntValue == postObject.getType()) {
                        return postObject.getContentMessage();
                    }
                }
            }
            return null;
        }

        public final boolean f(List<? extends PostObject> postObjects) {
            Intrinsics.j(postObjects, "postObjects");
            int size = postObjects.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int type = postObjects.get(i2).getType();
                if (type != 3 && type != 2) {
                    i++;
                }
            }
            return i == 1;
        }

        public final PostObject g(JSONObject jsonObject) {
            Intrinsics.j(jsonObject, "jsonObject");
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                int i = jsonObject.getInt("t");
                String string = jsonObject.toString();
                Intrinsics.i(string, "toString(...)");
                int i2 = 1;
                b bVarB = w.b((b) null, new Function1() { // from class: gs.n
                    public final Object invoke(Object obj) {
                        return PostObject.Companion.i((e) obj);
                    }
                }, 1, (Object) null);
                switch (i) {
                    case 1:
                        bVarB.a();
                        return (PostObject) bVarB.c(Text.INSTANCE.serializer(), string);
                    case 2:
                        bVarB.a();
                        return (PostObject) bVarB.c(Button.INSTANCE.serializer(), string);
                    case 3:
                        bVarB.a();
                        return (PostObject) bVarB.c(Header.INSTANCE.serializer(), string);
                    case 4:
                        bVarB.a();
                        return (PostObject) bVarB.c(Sticon.INSTANCE.serializer(), string);
                    case 5:
                        bVarB.a();
                        return (PostObject) bVarB.c(Image.INSTANCE.serializer(), string);
                    case 6:
                        bVarB.a();
                        return (PostObject) bVarB.c(Video.INSTANCE.serializer(), string);
                    case 7:
                        bVarB.a();
                        return (PostObject) bVarB.c(File.INSTANCE.serializer(), string);
                    case 8:
                        bVarB.a();
                        return (PostObject) bVarB.c(Schedule.INSTANCE.serializer(), string);
                    case 9:
                        bVarB.a();
                        return (PostObject) bVarB.c(Poll.INSTANCE.serializer(), string);
                    case 10:
                        bVarB.a();
                        return (PostObject) bVarB.c(Scrap.INSTANCE.serializer(), string);
                    case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                        bVarB.a();
                        return (PostObject) bVarB.c(Polls.INSTANCE.serializer(), string);
                    case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                        bVarB.a();
                        return (PostObject) bVarB.c(Quiz.INSTANCE.serializer(), string);
                    default:
                        return new Unknown(0, i2, defaultConstructorMarker);
                }
            } catch (Exception unused) {
                return null;
            }
        }

        public final List<PostObject> h(JSONArray array) {
            Intrinsics.j(array, "array");
            int length = array.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = array.getJSONObject(i);
                    Intrinsics.g(jSONObject);
                    PostObject postObjectG = g(jSONObject);
                    if (postObjectG != null) {
                        arrayList.add(postObjectG);
                    }
                } catch (JSONException unused) {
                }
            }
            return arrayList;
        }

        public final KSerializer<PostObject> serializer() {
            return c();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("7")
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002%$B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u0017\u0012\u0004\b#\u0010\u001b\u001a\u0004\b\"\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b!\u0010\u001f¨\u0006&"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$File;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "", "title", "count", "<init>", "(ILjava/lang/String;I)V", "seen0", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;ILjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "j", "(Lcom/kakao/talk/db/model/PostObject$File;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "b", "I", "e", "()I", "getType$annotations", "()V", "c", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "getTitle$annotations", "d", "h", "getCount$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class File extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String title;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int count;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$File$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$File;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<File> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.File.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$File;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$File;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$File;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<File> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("7", aVar, 3);
                j0.p("tt", true);
                j0.p("c", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final File deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                int i2;
                String str;
                String strH;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    String str2 = (String) cVarB.y(serialDescriptor, 0, Y0.a, (Object) null);
                    int iE = cVarB.e(serialDescriptor, 1);
                    str = str2;
                    strH = cVarB.h(serialDescriptor, 2);
                    i = iE;
                    i2 = 7;
                } else {
                    boolean z = true;
                    int iE2 = 0;
                    String str3 = null;
                    String strH2 = null;
                    int i3 = 0;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i3 |= 1;
                        } else if (iU == 1) {
                            iE2 = cVarB.e(serialDescriptor, 1);
                            i3 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            strH2 = cVarB.h(serialDescriptor, 2);
                            i3 |= 4;
                        }
                    }
                    i = iE2;
                    i2 = i3;
                    str = str3;
                    strH = strH2;
                }
                cVarB.c(serialDescriptor);
                return new File(i2, str, i, strH, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, File value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                File.j(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializer = Y0.a;
                return new KSerializer[]{Ny0.a.u(kSerializer), X.a, kSerializer};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public File() {
            this(0, (String) null, 0, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void j(File self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            if (output.o(serialDesc, 0) || self.title != null) {
                output.z(serialDesc, 0, Y0.a, self.title);
            }
            if (output.o(serialDesc, 1) || self.count != 1) {
                output.l(serialDesc, 1, self.count);
            }
            if (!output.o(serialDesc, 2)) {
                String contentMessage = self.getContentMessage();
                String string = App.I.a().getString(2132024395);
                Intrinsics.i(string, "getString(...)");
                if (Intrinsics.e(contentMessage, string)) {
                    return;
                }
            }
            output.n(serialDesc, 2, self.getContentMessage());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ File(int i, String str, int i2, String str2, T0 t0) {
            super(i, t0);
            this.type = 7;
            this.title = (i & 1) == 0 ? null : str;
            if ((i & 2) == 0) {
                this.count = 1;
            } else {
                this.count = i2;
            }
            if ((i & 4) != 0) {
                this.contentMessage = str2;
                return;
            }
            String string = App.I.a().getString(2132024395);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }

        public /* synthetic */ File(int i, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 7 : i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? 1 : i2);
        }

        public File(int i, String str, int i2) {
            super(null);
            this.type = i;
            this.title = str;
            this.count = i2;
            String string = App.I.a().getString(2132024395);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("3")
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000278B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBE\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u001dR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010#\u0012\u0004\b)\u0010&\u001a\u0004\b(\u0010\u001dR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010&\u001a\u0004\b,\u0010-R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010#\u0012\u0004\b0\u0010&\u001a\u0004\b/\u0010\u001dR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010&\u001a\u0004\b3\u00104R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b1\u00104¨\u00069"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Header;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "subtype", "Lcom/kakao/talk/db/model/PostObject$User;", "user", "duration", "", "fromChatLog", "<init>", "(IILcom/kakao/talk/db/model/PostObject$User;IZ)V", "seen0", "isUnknown", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/db/model/PostObject$User;IZZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/db/model/PostObject$Header;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "j", "getSubtype$annotations", "d", "Lcom/kakao/talk/db/model/PostObject$User;", "k", "()Lcom/kakao/talk/db/model/PostObject$User;", "getUser$annotations", "h", "getDuration$annotations", "f", "Z", "i", "()Z", "getFromChatLog$annotations", "g", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Header extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int subtype;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final User user;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int duration;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean fromChatLog;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean isUnknown;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Header$Companion;", "", "<init>", "()V", "SUBTYPE_NOTICE", "", "SUBTYPE_SHARED", "SUBTYPE_SCHEDULE_UPDATED", "SUBTYPE_SCHEDULE_CANCELLED", "SUBTYPE_SCHEDULE_ALARM", "SUBTYPE_POLL_CLOSED", "SUBTYPE_POLL_DELETED", "SUBTYPE_POLL_ALARM", "SUBTYPE_QUIZ_CREATE", "SUBTYPE_QUIZ_DELETED", "SUBTYPE_QUIZ_CLOSED", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Header;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Header> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Header.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Header;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Header;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Header;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Header> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("3", aVar, 5);
                j0.p("st", true);
                j0.p("u", true);
                j0.p("dr", true);
                j0.p("fc", true);
                j0.p("isUnknown", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Header deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                boolean zC;
                boolean zC2;
                int i;
                int i2;
                User user;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    User user2 = (User) cVarB.y(serialDescriptor, 1, User.a.a, (Object) null);
                    int iE2 = cVarB.e(serialDescriptor, 2);
                    zC = cVarB.C(serialDescriptor, 3);
                    zC2 = cVarB.C(serialDescriptor, 4);
                    i = iE2;
                    user = user2;
                    i2 = 31;
                } else {
                    boolean z = true;
                    iE = 0;
                    boolean zC3 = false;
                    int iE3 = 0;
                    int i3 = 0;
                    User user3 = null;
                    boolean zC4 = false;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            iE = cVarB.e(serialDescriptor, 0);
                            i3 |= 1;
                        } else if (iU == 1) {
                            user3 = (User) cVarB.y(serialDescriptor, 1, User.a.a, user3);
                            i3 |= 2;
                        } else if (iU == 2) {
                            iE3 = cVarB.e(serialDescriptor, 2);
                            i3 |= 4;
                        } else if (iU == 3) {
                            zC4 = cVarB.C(serialDescriptor, 3);
                            i3 |= 8;
                        } else {
                            if (iU != 4) {
                                throw new UnknownFieldException(iU);
                            }
                            zC3 = cVarB.C(serialDescriptor, 4);
                            i3 |= 16;
                        }
                    }
                    zC = zC4;
                    zC2 = zC3;
                    i = iE3;
                    i2 = i3;
                    user = user3;
                }
                int i4 = iE;
                cVarB.c(serialDescriptor);
                return new Header(i2, i4, user, i, zC, zC2, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Header value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Header.l(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializerU = Ny0.a.u(User.a.a);
                X x = X.a;
                i iVar = i.a;
                return new KSerializer[]{x, kSerializerU, x, iVar, iVar};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Header() {
            this(0, 0, (User) null, 0, false, 31, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void l(Header self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            boolean z = false;
            if (output.o(serialDesc, 0) || self.subtype != 0) {
                output.l(serialDesc, 0, self.subtype);
            }
            if (output.o(serialDesc, 1) || self.user != null) {
                output.z(serialDesc, 1, User.a.a, self.user);
            }
            if (output.o(serialDesc, 2) || self.duration != 0) {
                output.l(serialDesc, 2, self.duration);
            }
            if (output.o(serialDesc, 3) || self.fromChatLog) {
                output.m(serialDesc, 3, self.fromChatLog);
            }
            if (!output.o(serialDesc, 4)) {
                boolean isUnknown = self.getIsUnknown();
                switch (self.subtype) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                        break;
                    default:
                        z = true;
                        break;
                }
                if (isUnknown == z) {
                    return;
                }
            }
            output.m(serialDesc, 4, self.getIsUnknown());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return this.type == header.type && this.subtype == header.subtype && Intrinsics.e(this.user, header.user) && this.duration == header.duration && this.fromChatLog == header.fromChatLog;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getIsUnknown() {
            return this.isUnknown;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getDuration() {
            return this.duration;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.subtype)) * 31;
            User user = this.user;
            return ((((iHashCode + (user == null ? 0 : user.hashCode())) * 31) + Integer.hashCode(this.duration)) * 31) + Boolean.hashCode(this.fromChatLog);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getFromChatLog() {
            return this.fromChatLog;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getSubtype() {
            return this.subtype;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final User getUser() {
            return this.user;
        }

        public String toString() {
            return "Header(type=" + this.type + ", subtype=" + this.subtype + ", user=" + this.user + ", duration=" + this.duration + ", fromChatLog=" + this.fromChatLog + ")";
        }

        public /* synthetic */ Header(int i, int i2, User user, int i3, boolean z, boolean z2, T0 t0) {
            super(i, t0);
            this.type = 3;
            boolean z3 = false;
            if ((i & 1) == 0) {
                this.subtype = 0;
            } else {
                this.subtype = i2;
            }
            if ((i & 2) == 0) {
                this.user = null;
            } else {
                this.user = user;
            }
            if ((i & 4) == 0) {
                this.duration = 0;
            } else {
                this.duration = i3;
            }
            if ((i & 8) == 0) {
                this.fromChatLog = false;
            } else {
                this.fromChatLog = z;
            }
            if ((i & 16) != 0) {
                this.isUnknown = z2;
                return;
            }
            switch (this.subtype) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                    break;
                default:
                    z3 = true;
                    break;
            }
            this.isUnknown = z3;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
        public /* synthetic */ Header(int r2, int r3, com.kakao.talk.db.model.PostObject.User r4, int r5, boolean r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                if (r8 == 0) goto L5
                r2 = 3
            L5:
                r8 = r7 & 2
                r0 = 0
                if (r8 == 0) goto Lb
                r3 = r0
            Lb:
                r8 = r7 & 4
                if (r8 == 0) goto L10
                r4 = 0
            L10:
                r8 = r7 & 8
                if (r8 == 0) goto L15
                r5 = r0
            L15:
                r7 = r7 & 16
                if (r7 == 0) goto L20
                r8 = r0
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L26
            L20:
                r8 = r6
                r7 = r5
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L26:
                r3.<init>(r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Header.<init>(int, int, com.kakao.talk.db.model.PostObject$User, int, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public Header(int i, int i2, User user, int i3, boolean z) {
            boolean z2;
            super(null);
            this.type = i;
            this.subtype = i2;
            this.user = user;
            this.duration = i3;
            this.fromChatLog = z;
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                    z2 = false;
                    break;
                default:
                    z2 = true;
                    break;
            }
            this.isUnknown = z2;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("5")
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBE\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001cR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010%\u001a\u0004\b(\u0010)R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\"\u0012\u0004\b-\u0010%\u001a\u0004\b,\u0010\u001cR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010.\u0012\u0004\b1\u0010%\u001a\u0004\b/\u00100R\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b+\u0010\u001a¨\u00066"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Image;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "", "", "thumbnails", "count", "", "gif", "<init>", "(ILjava/util/List;IZ)V", "seen0", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/util/List;IZLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/db/model/PostObject$Image;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "Ljava/util/List;", "k", "()Ljava/util/List;", "getThumbnails$annotations", "d", "i", "getCount$annotations", "Z", "j", "()Z", "getGif$annotations", "f", "Ljava/lang/String;", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Image extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int g = 8;

        @JvmField
        public static final KSerializer<Object>[] h = {new Qy0.f<>(Y0.a), null, null, null};

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> thumbnails;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final int count;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean gif;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Image$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Image;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<Image> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Image.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Image;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Image;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Image;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Image> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("5", aVar, 4);
                j0.p("th", true);
                j0.p("c", true);
                j0.p("g", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Image deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                boolean z;
                int i;
                List list;
                String strH;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                My0.c[] cVarArr = Image.h;
                if (cVarB.i()) {
                    List list2 = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], (Object) null);
                    iE = cVarB.e(serialDescriptor, 1);
                    boolean zBooleanValue = ((Boolean) cVarB.s(serialDescriptor, 2, C2551l.a, Boolean.FALSE)).booleanValue();
                    list = list2;
                    strH = cVarB.h(serialDescriptor, 3);
                    z = zBooleanValue;
                    i = 15;
                } else {
                    boolean z2 = true;
                    iE = 0;
                    int i2 = 0;
                    List list3 = null;
                    String strH2 = null;
                    boolean zBooleanValue2 = false;
                    while (z2) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z2 = false;
                        } else if (iU == 0) {
                            list3 = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], list3);
                            i2 |= 1;
                        } else if (iU == 1) {
                            iE = cVarB.e(serialDescriptor, 1);
                            i2 |= 2;
                        } else if (iU == 2) {
                            zBooleanValue2 = ((Boolean) cVarB.s(serialDescriptor, 2, C2551l.a, Boolean.valueOf(zBooleanValue2))).booleanValue();
                            i2 |= 4;
                        } else {
                            if (iU != 3) {
                                throw new UnknownFieldException(iU);
                            }
                            strH2 = cVarB.h(serialDescriptor, 3);
                            i2 |= 8;
                        }
                    }
                    z = zBooleanValue2;
                    i = i2;
                    list = list3;
                    strH = strH2;
                }
                int i3 = iE;
                cVarB.c(serialDescriptor);
                return new Image(i, list, i3, z, strH, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Image value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Image.l(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{Image.h[0], X.a, C2551l.a, Y0.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Image() {
            this(0, (List) null, 0, false, 15, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void l(Image self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            p[] pVarArr = h;
            if (output.o(serialDesc, 0) || !Intrinsics.e(self.thumbnails, CollectionsKt.emptyList())) {
                output.B(serialDesc, 0, pVarArr[0], self.thumbnails);
            }
            if (output.o(serialDesc, 1) || self.count != 0) {
                output.l(serialDesc, 1, self.count);
            }
            if (output.o(serialDesc, 2) || self.gif) {
                output.B(serialDesc, 2, C2551l.a, Boolean.valueOf(self.gif));
            }
            if (!output.o(serialDesc, 3)) {
                String contentMessage = self.getContentMessage();
                String string = App.I.a().getString(2132024396);
                Intrinsics.i(string, "getString(...)");
                if (Intrinsics.e(contentMessage, string)) {
                    return;
                }
            }
            output.n(serialDesc, 3, self.getContentMessage());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return this.type == image.type && Intrinsics.e(this.thumbnails, image.thumbnails) && this.count == image.count && this.gif == image.gif;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.type) * 31) + this.thumbnails.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Boolean.hashCode(this.gif);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getGif() {
            return this.gif;
        }

        public final List<String> k() {
            return this.thumbnails;
        }

        public String toString() {
            return "Image(type=" + this.type + ", thumbnails=" + this.thumbnails + ", count=" + this.count + ", gif=" + this.gif + ")";
        }

        public /* synthetic */ Image(int i, List list, int i2, boolean z, String str, T0 t0) {
            super(i, t0);
            this.type = 5;
            this.thumbnails = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
            if ((i & 2) == 0) {
                this.count = 0;
            } else {
                this.count = i2;
            }
            if ((i & 4) == 0) {
                this.gif = false;
            } else {
                this.gif = z;
            }
            if ((i & 8) != 0) {
                this.contentMessage = str;
                return;
            }
            String string = App.I.a().getString(2132024396);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }

        public /* synthetic */ Image(int i, List list, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 5 : i, (i3 & 2) != 0 ? CollectionsKt.emptyList() : list, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(int i, List<String> list, int i2, boolean z) {
            super(null);
            Intrinsics.j(list, "thumbnails");
            this.type = i;
            this.thumbnails = list;
            this.count = i2;
            this.gif = z;
            String string = App.I.a().getString(2132024396);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("9")
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0003?>@BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rBa\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\f\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010 R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010&\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010 R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b0\u0010)\u001a\u0004\b/\u0010\u001eR \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010.\u0012\u0004\b2\u0010)\u001a\u0004\b1\u0010\u001eR&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010)\u001a\u0004\b5\u00106R \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010&\u0012\u0004\b:\u0010)\u001a\u0004\b9\u0010 R\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b3\u0010=R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b-\u0010\u001e¨\u0006A"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Poll;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "subtype", "", "title", "itemType", "", "Lcom/kakao/talk/db/model/PostObject$Poll$Item;", "items", "notVotedCount", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "seen0", "", "isUnknown", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;IZLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "n", "(Lcom/kakao/talk/db/model/PostObject$Poll;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "l", "getSubtype$annotations", "d", "Ljava/lang/String;", "m", "getTitle$annotations", "i", "getItemType$annotations", "f", "Ljava/util/List;", "j", "()Ljava/util/List;", "getItems$annotations", "g", "k", "getNotVotedCount$annotations", "h", "Z", "()Z", "Companion", "Item", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Poll extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int j = 8;

        @JvmField
        public static final KSerializer<Object>[] k = {null, null, null, new Qy0.f<>(Item.a.a), null, null, null};

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int subtype;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String itemType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final List<Item> items;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final int notVotedCount;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean isUnknown;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Poll$Companion;", "", "<init>", "()V", "SUBTYPE_NONE", "", "SUBTYPE_CREATED", "SUBTYPE_DELETED", "SUBTYPE_CLOSED", "SUBTYPE_ALARM", "ITEM_TYPE_TEXT", "", "ITEM_TYPE_DATE", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Poll;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Poll> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\u001c\"B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\u0015R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u0012\u0004\b!\u0010 \u001a\u0004\b\u001c\u0010\u0015¨\u0006#"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Poll$Item;", "", "", "title", "thumbnail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/db/model/PostObject$Poll$Item;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getTitle$annotations", "()V", "getThumbnail$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @o
        public static final /* data */ class Item {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String thumbnail;

            /* JADX INFO: compiled from: PostObject.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Poll$Item$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Poll$Item;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public Companion() {
                }

                public final KSerializer<Item> serializer() {
                    return a.a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX INFO: compiled from: PostObject.kt */
            @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Poll.Item.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Poll$Item;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Poll$Item;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Poll$Item;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Deprecated
            public /* synthetic */ class a implements N<Item> {
                public static final a a;
                public static final int b;
                private static final SerialDescriptor descriptor;

                static {
                    a aVar = new a();
                    a = aVar;
                    b = 8;
                    J0 j0 = new J0("com.kakao.talk.db.model.PostObject.Poll.Item", aVar, 2);
                    j0.p("tt", true);
                    j0.p("th", true);
                    descriptor = j0;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Item deserialize(Decoder decoder) throws UnknownFieldException {
                    String str;
                    int i;
                    String str2;
                    Intrinsics.j(decoder, "decoder");
                    SerialDescriptor serialDescriptor = descriptor;
                    c cVarB = decoder.b(serialDescriptor);
                    T0 t0 = null;
                    if (cVarB.i()) {
                        Y0 y0 = Y0.a;
                        str2 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                        str = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                        i = 3;
                    } else {
                        boolean z = true;
                        int i2 = 0;
                        str = null;
                        String str3 = null;
                        while (z) {
                            int iU = cVarB.u(serialDescriptor);
                            if (iU == -1) {
                                z = false;
                            } else if (iU == 0) {
                                str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                                i2 |= 1;
                            } else {
                                if (iU != 1) {
                                    throw new UnknownFieldException(iU);
                                }
                                str = (String) cVarB.y(serialDescriptor, 1, Y0.a, str);
                                i2 |= 2;
                            }
                        }
                        i = i2;
                        str2 = str3;
                    }
                    cVarB.c(serialDescriptor);
                    return new Item(i, str2, str, t0);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(Encoder encoder, Item value) {
                    Intrinsics.j(encoder, "encoder");
                    Intrinsics.j(value, "value");
                    SerialDescriptor serialDescriptor = descriptor;
                    d dVarB = encoder.b(serialDescriptor);
                    Item.c(value, dVarB, serialDescriptor);
                    dVarB.c(serialDescriptor);
                }

                public final KSerializer<?>[] childSerializers() {
                    Y0 y0 = Y0.a;
                    return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0)};
                }

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public Item() {
                String str = null;
                this(str, str, 3, (DefaultConstructorMarker) str);
            }

            @JvmStatic
            public static final /* synthetic */ void c(Item self, d output, SerialDescriptor serialDesc) {
                if (output.o(serialDesc, 0) || self.title != null) {
                    output.z(serialDesc, 0, Y0.a, self.title);
                }
                if (!output.o(serialDesc, 1) && self.thumbnail == null) {
                    return;
                }
                output.z(serialDesc, 1, Y0.a, self.thumbnail);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getThumbnail() {
                return this.thumbnail;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Item)) {
                    return false;
                }
                Item item = (Item) other;
                return Intrinsics.e(this.title, item.title) && Intrinsics.e(this.thumbnail, item.thumbnail);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.thumbnail;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "Item(title=" + this.title + ", thumbnail=" + this.thumbnail + ")";
            }

            public /* synthetic */ Item(int i, String str, String str2, T0 t0) {
                if ((i & 1) == 0) {
                    this.title = null;
                } else {
                    this.title = str;
                }
                if ((i & 2) == 0) {
                    this.thumbnail = null;
                } else {
                    this.thumbnail = str2;
                }
            }

            public Item(String str, String str2) {
                this.title = str;
                this.thumbnail = str2;
            }

            public /* synthetic */ Item(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Poll.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Poll;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Poll;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Poll;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Poll> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("9", aVar, 7);
                j0.p("st", true);
                j0.p("tt", true);
                j0.p("ittpe", true);
                j0.p("its", true);
                j0.p("nvc", true);
                j0.p("isUnknown", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Poll deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                String str;
                List list;
                boolean z;
                int i;
                int i2;
                String str2;
                String str3;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                My0.c[] cVarArr = Poll.k;
                int i3 = 6;
                int i4 = 5;
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    Y0 y0 = Y0.a;
                    String str4 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    String strH = cVarB.h(serialDescriptor, 2);
                    List list2 = (List) cVarB.s(serialDescriptor, 3, cVarArr[3], (Object) null);
                    int iE2 = cVarB.e(serialDescriptor, 4);
                    boolean zC = cVarB.C(serialDescriptor, 5);
                    list = list2;
                    str = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                    z = zC;
                    i = iE2;
                    str3 = strH;
                    i2 = 127;
                    str2 = str4;
                } else {
                    boolean z2 = true;
                    iE = 0;
                    int iE3 = 0;
                    int i5 = 0;
                    String str5 = null;
                    String str6 = null;
                    String strH2 = null;
                    boolean zC2 = false;
                    List list3 = null;
                    while (z2) {
                        int iU = cVarB.u(serialDescriptor);
                        switch (iU) {
                            case -1:
                                z2 = false;
                                i3 = 6;
                                break;
                            case 0:
                                iE = cVarB.e(serialDescriptor, 0);
                                i5 |= 1;
                                i3 = 6;
                                i4 = 5;
                                break;
                            case 1:
                                str6 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str6);
                                i5 |= 2;
                                i3 = 6;
                                i4 = 5;
                                break;
                            case 2:
                                strH2 = cVarB.h(serialDescriptor, 2);
                                i5 |= 4;
                                break;
                            case 3:
                                list3 = (List) cVarB.s(serialDescriptor, 3, cVarArr[3], list3);
                                i5 |= 8;
                                break;
                            case 4:
                                iE3 = cVarB.e(serialDescriptor, 4);
                                i5 |= 16;
                                break;
                            case 5:
                                zC2 = cVarB.C(serialDescriptor, i4);
                                i5 |= 32;
                                break;
                            case 6:
                                str5 = (String) cVarB.y(serialDescriptor, i3, Y0.a, str5);
                                i5 |= 64;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    str = str5;
                    list = list3;
                    z = zC2;
                    i = iE3;
                    i2 = i5;
                    str2 = str6;
                    str3 = strH2;
                }
                int i6 = iE;
                cVarB.c(serialDescriptor);
                return new Poll(i2, i6, str2, str3, list, i, z, str, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Poll value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Poll.n(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?>[] kSerializerArr = Poll.k;
                KSerializer<?> kSerializer = Y0.a;
                KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
                KSerializer<?> kSerializer2 = kSerializerArr[3];
                KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
                X x = X.a;
                return new KSerializer[]{x, kSerializerU, kSerializer, kSerializer2, x, i.a, kSerializerU2};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Poll() {
            this(0, 0, null, null, null, 0, 63, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final /* synthetic */ void n(com.kakao.talk.db.model.PostObject.Poll r7, Py0.d r8, kotlinx.serialization.descriptors.SerialDescriptor r9) {
            /*
                com.kakao.talk.db.model.PostObject.g(r7, r8, r9)
                kotlinx.serialization.KSerializer<java.lang.Object>[] r0 = com.kakao.talk.db.model.PostObject.Poll.k
                r1 = 0
                boolean r2 = r8.o(r9, r1)
                if (r2 == 0) goto Ld
                goto L11
            Ld:
                int r2 = r7.subtype
                if (r2 == 0) goto L16
            L11:
                int r2 = r7.subtype
                r8.l(r9, r1, r2)
            L16:
                r2 = 1
                boolean r3 = r8.o(r9, r2)
                if (r3 == 0) goto L1e
                goto L22
            L1e:
                java.lang.String r3 = r7.title
                if (r3 == 0) goto L29
            L22:
                Qy0.Y0 r3 = Qy0.Y0.a
                java.lang.String r4 = r7.title
                r8.z(r9, r2, r3, r4)
            L29:
                r3 = 2
                boolean r4 = r8.o(r9, r3)
                if (r4 == 0) goto L31
                goto L3b
            L31:
                java.lang.String r4 = r7.itemType
                java.lang.String r5 = "text"
                boolean r4 = kotlin.jvm.internal.Intrinsics.e(r4, r5)
                if (r4 != 0) goto L40
            L3b:
                java.lang.String r4 = r7.itemType
                r8.n(r9, r3, r4)
            L40:
                r4 = 3
                boolean r5 = r8.o(r9, r4)
                if (r5 == 0) goto L48
                goto L54
            L48:
                java.util.List<com.kakao.talk.db.model.PostObject$Poll$Item> r5 = r7.items
                java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
                boolean r5 = kotlin.jvm.internal.Intrinsics.e(r5, r6)
                if (r5 != 0) goto L5d
            L54:
                r0 = r0[r4]
                My0.p r0 = (My0.p) r0
                java.util.List<com.kakao.talk.db.model.PostObject$Poll$Item> r5 = r7.items
                r8.B(r9, r4, r0, r5)
            L5d:
                r0 = 4
                boolean r4 = r8.o(r9, r0)
                if (r4 == 0) goto L65
                goto L69
            L65:
                int r4 = r7.notVotedCount
                if (r4 == 0) goto L6e
            L69:
                int r4 = r7.notVotedCount
                r8.l(r9, r0, r4)
            L6e:
                r4 = 5
                boolean r5 = r8.o(r9, r4)
                if (r5 == 0) goto L76
                goto L89
            L76:
                boolean r5 = r7.getIsUnknown()
                int r6 = r7.subtype
                if (r6 == 0) goto L87
                if (r6 == r2) goto L87
                if (r6 == r3) goto L87
                if (r6 == r0) goto L87
                if (r6 == r4) goto L87
                r1 = r2
            L87:
                if (r5 == r1) goto L90
            L89:
                boolean r0 = r7.getIsUnknown()
                r8.m(r9, r4, r0)
            L90:
                r0 = 6
                boolean r1 = r8.o(r9, r0)
                if (r1 == 0) goto L98
                goto La4
            L98:
                java.lang.String r1 = r7.getContentMessage()
                java.lang.String r2 = r7.title
                boolean r1 = kotlin.jvm.internal.Intrinsics.e(r1, r2)
                if (r1 != 0) goto Lad
            La4:
                Qy0.Y0 r1 = Qy0.Y0.a
                java.lang.String r7 = r7.getContentMessage()
                r8.z(r9, r0, r1, r7)
            Lad:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Poll.n(com.kakao.talk.db.model.PostObject$Poll, Py0.d, kotlinx.serialization.descriptors.SerialDescriptor):void");
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Poll)) {
                return false;
            }
            Poll poll = (Poll) other;
            return this.type == poll.type && this.subtype == poll.subtype && Intrinsics.e(this.title, poll.title) && Intrinsics.e(this.itemType, poll.itemType) && Intrinsics.e(this.items, poll.items) && this.notVotedCount == poll.notVotedCount;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getIsUnknown() {
            return this.isUnknown;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.subtype)) * 31;
            String str = this.title;
            return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.itemType.hashCode()) * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.notVotedCount);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getItemType() {
            return this.itemType;
        }

        public final List<Item> j() {
            return this.items;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getNotVotedCount() {
            return this.notVotedCount;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getSubtype() {
            return this.subtype;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public String toString() {
            return "Poll(type=" + this.type + ", subtype=" + this.subtype + ", title=" + this.title + ", itemType=" + this.itemType + ", items=" + this.items + ", notVotedCount=" + this.notVotedCount + ")";
        }

        public /* synthetic */ Poll(int i, int i2, String str, String str2, List list, int i3, boolean z, String str3, T0 t0) {
            super(i, t0);
            this.type = 9;
            boolean z2 = false;
            if ((i & 1) == 0) {
                this.subtype = 0;
            } else {
                this.subtype = i2;
            }
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 4) == 0) {
                this.itemType = "text";
            } else {
                this.itemType = str2;
            }
            if ((i & 8) == 0) {
                this.items = CollectionsKt.emptyList();
            } else {
                this.items = list;
            }
            if ((i & 16) == 0) {
                this.notVotedCount = 0;
            } else {
                this.notVotedCount = i3;
            }
            if ((i & 32) == 0) {
                int i4 = this.subtype;
                if (i4 != 0 && i4 != 1 && i4 != 2 && i4 != 4 && i4 != 5) {
                    z2 = true;
                }
                this.isUnknown = z2;
            } else {
                this.isUnknown = z;
            }
            if ((i & 64) == 0) {
                this.contentMessage = this.title;
            } else {
                this.contentMessage = str3;
            }
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
        public /* synthetic */ Poll(int r2, int r3, java.lang.String r4, java.lang.String r5, java.util.List r6, int r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            /*
                r1 = this;
                r9 = r8 & 1
                if (r9 == 0) goto L6
                r2 = 9
            L6:
                r9 = r8 & 2
                r0 = 0
                if (r9 == 0) goto Lc
                r3 = r0
            Lc:
                r9 = r8 & 4
                if (r9 == 0) goto L11
                r4 = 0
            L11:
                r9 = r8 & 8
                if (r9 == 0) goto L17
                java.lang.String r5 = "text"
            L17:
                r9 = r8 & 16
                if (r9 == 0) goto L1f
                java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            L1f:
                r8 = r8 & 32
                if (r8 == 0) goto L2b
                r9 = r0
                r7 = r5
                r8 = r6
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
                goto L32
            L2b:
                r9 = r7
                r8 = r6
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
            L32:
                r3.<init>(r4, r5, r6, r7, r8, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Poll.<init>(int, int, java.lang.String, java.lang.String, java.util.List, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Poll(int r2, int r3, java.lang.String r4, java.lang.String r5, java.util.List<com.kakao.talk.db.model.PostObject.Poll.Item> r6, int r7) {
            /*
                r1 = this;
                java.lang.String r0 = "itemType"
                kotlin.jvm.internal.Intrinsics.j(r5, r0)
                java.lang.String r0 = "items"
                kotlin.jvm.internal.Intrinsics.j(r6, r0)
                r0 = 0
                r1.<init>(r0)
                r1.type = r2
                r1.subtype = r3
                r1.title = r4
                r1.itemType = r5
                r1.items = r6
                r1.notVotedCount = r7
                if (r3 == 0) goto L29
                r2 = 1
                if (r3 == r2) goto L29
                r5 = 2
                if (r3 == r5) goto L29
                r5 = 4
                if (r3 == r5) goto L29
                r5 = 5
                if (r3 == r5) goto L29
                goto L2a
            L29:
                r2 = 0
            L2a:
                r1.isUnknown = r2
                r1.contentMessage = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Poll.<init>(int, int, java.lang.String, java.lang.String, java.util.List, int):void");
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002\u001f*B-\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010 \u0012\u0004\b%\u0010#\u001a\u0004\b$\u0010\u0018R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b)\u0010#\u001a\u0004\b&\u0010(¨\u0006+"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$PollDetail;", "", "", "title", "itemType", "", "Lcom/kakao/talk/db/model/PostObject$Poll$Item;", "items", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/db/model/PostObject$PollDetail;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "getTitle$annotations", "()V", "b", "getItemType$annotations", "c", "Ljava/util/List;", "()Ljava/util/List;", "getItems$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class PollDetail {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int d = 8;

        @JvmField
        public static final KSerializer<Object>[] e = {null, null, new Qy0.f<>(Poll.Item.a.a)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String itemType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Poll.Item> items;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$PollDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$PollDetail;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<PollDetail> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.PollDetail.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$PollDetail;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$PollDetail;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$PollDetail;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<PollDetail> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.db.model.PostObject.PollDetail", aVar, 3);
                j0.p("tt", true);
                j0.p("ittpe", true);
                j0.p("its", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PollDetail deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                List list;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                My0.c[] cVarArr = PollDetail.e;
                String str3 = null;
                if (cVarB.i()) {
                    String str4 = (String) cVarB.y(serialDescriptor, 0, Y0.a, (Object) null);
                    String strH = cVarB.h(serialDescriptor, 1);
                    list = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], (Object) null);
                    str = str4;
                    i = 7;
                    str2 = strH;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    String strH2 = null;
                    List list2 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i2 |= 1;
                        } else if (iU == 1) {
                            strH2 = cVarB.h(serialDescriptor, 1);
                            i2 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            list2 = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], list2);
                            i2 |= 4;
                        }
                    }
                    i = i2;
                    str = str3;
                    str2 = strH2;
                    list = list2;
                }
                cVarB.c(serialDescriptor);
                return new PollDetail(i, str, str2, list, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, PollDetail value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                PollDetail.e(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?>[] kSerializerArr = PollDetail.e;
                KSerializer<?> kSerializer = Y0.a;
                return new KSerializer[]{Ny0.a.u(kSerializer), kSerializer, kSerializerArr[2]};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public PollDetail() {
            this((String) null, (String) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void e(PollDetail self, d output, SerialDescriptor serialDesc) {
            p[] pVarArr = e;
            if (output.o(serialDesc, 0) || self.title != null) {
                output.z(serialDesc, 0, Y0.a, self.title);
            }
            if (output.o(serialDesc, 1) || !Intrinsics.e(self.itemType, "text")) {
                output.n(serialDesc, 1, self.itemType);
            }
            if (!output.o(serialDesc, 2) && Intrinsics.e(self.items, CollectionsKt.emptyList())) {
                return;
            }
            output.B(serialDesc, 2, pVarArr[2], self.items);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getItemType() {
            return this.itemType;
        }

        public final List<Poll.Item> c() {
            return this.items;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PollDetail)) {
                return false;
            }
            PollDetail pollDetail = (PollDetail) other;
            return Intrinsics.e(this.title, pollDetail.title) && Intrinsics.e(this.itemType, pollDetail.itemType) && Intrinsics.e(this.items, pollDetail.items);
        }

        public int hashCode() {
            String str = this.title;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.itemType.hashCode()) * 31) + this.items.hashCode();
        }

        public String toString() {
            return "PollDetail(title=" + this.title + ", itemType=" + this.itemType + ", items=" + this.items + ")";
        }

        public /* synthetic */ PollDetail(int i, String str, String str2, List list, T0 t0) {
            this.title = (i & 1) == 0 ? null : str;
            if ((i & 2) == 0) {
                this.itemType = "text";
            } else {
                this.itemType = str2;
            }
            if ((i & 4) == 0) {
                this.items = CollectionsKt.emptyList();
            } else {
                this.items = list;
            }
        }

        public PollDetail(String str, String str2, List<Poll.Item> list) {
            Intrinsics.j(str2, "itemType");
            Intrinsics.j(list, "items");
            this.title = str;
            this.itemType = str2;
            this.items = list;
        }

        public /* synthetic */ PollDetail(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "text" : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("11")
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00029:B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\t\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u001eR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010$\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u001eR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010'\u001a\u0004\b-\u0010.R(\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010$\u0012\u0004\b3\u0010'\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u00102R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b+\u0010\u001c¨\u0006;"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Polls;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "subtype", "", "Lcom/kakao/talk/db/model/PostObject$PollDetail;", "pollDetails", "notVotedCount", "<init>", "(IILjava/util/List;I)V", "seen0", "", "isUnknown", "", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/util/List;IZLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/db/model/PostObject$Polls;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "k", "getSubtype$annotations", "d", "Ljava/util/List;", "j", "()Ljava/util/List;", "getPollDetails$annotations", "i", "setNotVotedCount", "(I)V", "getNotVotedCount$annotations", "f", "Z", "()Z", "g", "Ljava/lang/String;", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Polls extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int h = 8;

        @JvmField
        public static final KSerializer<Object>[] i = {null, new Qy0.f<>(PollDetail.a.a), null, null, null};

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int subtype;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<PollDetail> pollDetails;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public int notVotedCount;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean isUnknown;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Polls$Companion;", "", "<init>", "()V", "SUBTYPE_NONE", "", "SUBTYPE_CREATED", "SUBTYPE_DELETED", "SUBTYPE_CLOSED", "SUBTYPE_ALARM", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Polls;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Polls> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Polls.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Polls;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Polls;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Polls;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Polls> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("11", aVar, 5);
                j0.p("st", true);
                j0.p("pds", true);
                j0.p("nvc", true);
                j0.p("isUnknown", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Polls deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                boolean zC;
                int i;
                int i2;
                List list;
                String strH;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                My0.c[] cVarArr = Polls.i;
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    List list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                    int iE2 = cVarB.e(serialDescriptor, 2);
                    list = list2;
                    zC = cVarB.C(serialDescriptor, 3);
                    strH = cVarB.h(serialDescriptor, 4);
                    i = iE2;
                    i2 = 31;
                } else {
                    boolean z = true;
                    iE = 0;
                    int iE3 = 0;
                    int i3 = 0;
                    List list3 = null;
                    String strH2 = null;
                    boolean zC2 = false;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            iE = cVarB.e(serialDescriptor, 0);
                            i3 |= 1;
                        } else if (iU == 1) {
                            list3 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list3);
                            i3 |= 2;
                        } else if (iU == 2) {
                            iE3 = cVarB.e(serialDescriptor, 2);
                            i3 |= 4;
                        } else if (iU == 3) {
                            zC2 = cVarB.C(serialDescriptor, 3);
                            i3 |= 8;
                        } else {
                            if (iU != 4) {
                                throw new UnknownFieldException(iU);
                            }
                            strH2 = cVarB.h(serialDescriptor, 4);
                            i3 |= 16;
                        }
                    }
                    zC = zC2;
                    i = iE3;
                    i2 = i3;
                    list = list3;
                    strH = strH2;
                }
                int i4 = iE;
                cVarB.c(serialDescriptor);
                return new Polls(i2, i4, list, i, zC, strH, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Polls value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Polls.l(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializer = Polls.i[1];
                X x = X.a;
                return new KSerializer[]{x, kSerializer, x, i.a, Y0.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Polls() {
            this(0, 0, null, 0, 15, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final /* synthetic */ void l(com.kakao.talk.db.model.PostObject.Polls r7, Py0.d r8, kotlinx.serialization.descriptors.SerialDescriptor r9) {
            /*
                com.kakao.talk.db.model.PostObject.g(r7, r8, r9)
                kotlinx.serialization.KSerializer<java.lang.Object>[] r0 = com.kakao.talk.db.model.PostObject.Polls.i
                r1 = 0
                boolean r2 = r8.o(r9, r1)
                if (r2 == 0) goto Ld
                goto L11
            Ld:
                int r2 = r7.subtype
                if (r2 == 0) goto L16
            L11:
                int r2 = r7.subtype
                r8.l(r9, r1, r2)
            L16:
                r2 = 1
                boolean r3 = r8.o(r9, r2)
                if (r3 == 0) goto L1e
                goto L2a
            L1e:
                java.util.List<com.kakao.talk.db.model.PostObject$PollDetail> r3 = r7.pollDetails
                java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
                boolean r3 = kotlin.jvm.internal.Intrinsics.e(r3, r4)
                if (r3 != 0) goto L33
            L2a:
                r0 = r0[r2]
                My0.p r0 = (My0.p) r0
                java.util.List<com.kakao.talk.db.model.PostObject$PollDetail> r3 = r7.pollDetails
                r8.B(r9, r2, r0, r3)
            L33:
                r0 = 2
                boolean r3 = r8.o(r9, r0)
                if (r3 == 0) goto L3b
                goto L3f
            L3b:
                int r3 = r7.notVotedCount
                if (r3 == 0) goto L44
            L3f:
                int r3 = r7.notVotedCount
                r8.l(r9, r0, r3)
            L44:
                r3 = 3
                boolean r4 = r8.o(r9, r3)
                r5 = 4
                if (r4 == 0) goto L4d
                goto L61
            L4d:
                boolean r4 = r7.getIsUnknown()
                int r6 = r7.subtype
                if (r6 == 0) goto L5f
                if (r6 == r2) goto L5f
                if (r6 == r0) goto L5f
                if (r6 == r5) goto L5f
                r0 = 5
                if (r6 == r0) goto L5f
                r1 = r2
            L5f:
                if (r4 == r1) goto L68
            L61:
                boolean r0 = r7.getIsUnknown()
                r8.m(r9, r3, r0)
            L68:
                boolean r0 = r8.o(r9, r5)
                if (r0 == 0) goto L6f
                goto L8b
            L6f:
                java.lang.String r0 = r7.getContentMessage()
                java.util.List<com.kakao.talk.db.model.PostObject$PollDetail> r1 = r7.pollDetails
                java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
                com.kakao.talk.db.model.PostObject$PollDetail r1 = (com.kakao.talk.db.model.PostObject.PollDetail) r1
                if (r1 == 0) goto L83
                java.lang.String r1 = r1.getTitle()
                if (r1 != 0) goto L85
            L83:
                java.lang.String r1 = ""
            L85:
                boolean r0 = kotlin.jvm.internal.Intrinsics.e(r0, r1)
                if (r0 != 0) goto L92
            L8b:
                java.lang.String r7 = r7.getContentMessage()
                r8.n(r9, r5, r7)
            L92:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Polls.l(com.kakao.talk.db.model.PostObject$Polls, Py0.d, kotlinx.serialization.descriptors.SerialDescriptor):void");
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Polls)) {
                return false;
            }
            Polls polls = (Polls) other;
            return this.type == polls.type && this.subtype == polls.subtype && Intrinsics.e(this.pollDetails, polls.pollDetails) && this.notVotedCount == polls.notVotedCount;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getIsUnknown() {
            return this.isUnknown;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.subtype)) * 31) + this.pollDetails.hashCode()) * 31) + Integer.hashCode(this.notVotedCount);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getNotVotedCount() {
            return this.notVotedCount;
        }

        public final List<PollDetail> j() {
            return this.pollDetails;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getSubtype() {
            return this.subtype;
        }

        public String toString() {
            return "Polls(type=" + this.type + ", subtype=" + this.subtype + ", pollDetails=" + this.pollDetails + ", notVotedCount=" + this.notVotedCount + ")";
        }

        public /* synthetic */ Polls(int i2, int i3, List list, int i4, boolean z, String str, T0 t0) {
            String title;
            super(i2, t0);
            this.type = 11;
            boolean z2 = false;
            if ((i2 & 1) == 0) {
                this.subtype = 0;
            } else {
                this.subtype = i3;
            }
            if ((i2 & 2) == 0) {
                this.pollDetails = CollectionsKt.emptyList();
            } else {
                this.pollDetails = list;
            }
            if ((i2 & 4) == 0) {
                this.notVotedCount = 0;
            } else {
                this.notVotedCount = i4;
            }
            if ((i2 & 8) == 0) {
                int i5 = this.subtype;
                if (i5 != 0 && i5 != 1 && i5 != 2 && i5 != 4 && i5 != 5) {
                    z2 = true;
                }
                this.isUnknown = z2;
            } else {
                this.isUnknown = z;
            }
            if ((i2 & 16) != 0) {
                this.contentMessage = str;
            } else {
                PollDetail pollDetail = (PollDetail) CollectionsKt.firstOrNull(this.pollDetails);
                this.contentMessage = (pollDetail == null || (title = pollDetail.getTitle()) == null) ? "" : title;
            }
        }

        public /* synthetic */ Polls(int i2, int i3, List list, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 11 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? CollectionsKt.emptyList() : list, (i5 & 8) != 0 ? 0 : i4);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Polls(int r2, int r3, java.util.List<com.kakao.talk.db.model.PostObject.PollDetail> r4, int r5) {
            /*
                r1 = this;
                java.lang.String r0 = "pollDetails"
                kotlin.jvm.internal.Intrinsics.j(r4, r0)
                r0 = 0
                r1.<init>(r0)
                r1.type = r2
                r1.subtype = r3
                r1.pollDetails = r4
                r1.notVotedCount = r5
                if (r3 == 0) goto L20
                r2 = 1
                if (r3 == r2) goto L20
                r5 = 2
                if (r3 == r5) goto L20
                r5 = 4
                if (r3 == r5) goto L20
                r5 = 5
                if (r3 == r5) goto L20
                goto L21
            L20:
                r2 = 0
            L21:
                r1.isUnknown = r2
                java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r4)
                com.kakao.talk.db.model.PostObject$PollDetail r2 = (com.kakao.talk.db.model.PostObject.PollDetail) r2
                if (r2 == 0) goto L31
                java.lang.String r2 = r2.getTitle()
                if (r2 != 0) goto L33
            L31:
                java.lang.String r2 = ""
            L33:
                r1.contentMessage = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Polls.<init>(int, int, java.util.List, int):void");
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("12")
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b \b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0003>=?BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bBY\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\n\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u001fR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010%\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010\u001fR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010(\u001a\u0004\b.\u0010/R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u00101\u0012\u0004\b4\u0010(\u001a\u0004\b2\u00103R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00101\u0012\u0004\b7\u0010(\u001a\u0004\b6\u00103R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b,\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b5\u0010<¨\u0006@"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Quiz;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "subtype", "", "Lcom/kakao/talk/db/model/PostObject$QuizDetail;", "quizDetails", "correctCount", "timeLimit", "<init>", "(IILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "", "contentMessage", "", "isUnknown", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/db/model/PostObject$Quiz;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "j", "getSubtype$annotations", "d", "Ljava/util/List;", "i", "()Ljava/util/List;", "getQuizDetails$annotations", "Ljava/lang/Integer;", "getCorrectCount", "()Ljava/lang/Integer;", "getCorrectCount$annotations", "f", "k", "getTimeLimit$annotations", "g", "Ljava/lang/String;", "h", "Z", "()Z", "Companion", "Item", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Quiz extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int i = 8;

        @JvmField
        public static final KSerializer<Object>[] j = {null, new Qy0.f<>(QuizDetail.a.a), null, null, null, null};

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int subtype;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<QuizDetail> quizDetails;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final Integer correctCount;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final Integer timeLimit;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean isUnknown;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Quiz$Companion;", "", "<init>", "()V", "SUBTYPE_NONE", "", "SUBTYPE_CREATED", "SUBTYPE_DELETED", "SUBTYPE_CLOSED", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Quiz;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Quiz> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\u001c\"B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\u0015R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u0012\u0004\b!\u0010 \u001a\u0004\b\u001c\u0010\u0015¨\u0006#"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Quiz$Item;", "", "", "title", "thumbnail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/db/model/PostObject$Quiz$Item;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getTitle$annotations", "()V", "getThumbnail$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @o
        public static final /* data */ class Item {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String thumbnail;

            /* JADX INFO: compiled from: PostObject.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Quiz$Item$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Quiz$Item;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public Companion() {
                }

                public final KSerializer<Item> serializer() {
                    return a.a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX INFO: compiled from: PostObject.kt */
            @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Quiz.Item.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Quiz$Item;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Quiz$Item;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Quiz$Item;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Deprecated
            public /* synthetic */ class a implements N<Item> {
                public static final a a;
                public static final int b;
                private static final SerialDescriptor descriptor;

                static {
                    a aVar = new a();
                    a = aVar;
                    b = 8;
                    J0 j0 = new J0("com.kakao.talk.db.model.PostObject.Quiz.Item", aVar, 2);
                    j0.p("tt", true);
                    j0.p("th", true);
                    descriptor = j0;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Item deserialize(Decoder decoder) throws UnknownFieldException {
                    String str;
                    int i;
                    String str2;
                    Intrinsics.j(decoder, "decoder");
                    SerialDescriptor serialDescriptor = descriptor;
                    c cVarB = decoder.b(serialDescriptor);
                    T0 t0 = null;
                    if (cVarB.i()) {
                        Y0 y0 = Y0.a;
                        str2 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                        str = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                        i = 3;
                    } else {
                        boolean z = true;
                        int i2 = 0;
                        str = null;
                        String str3 = null;
                        while (z) {
                            int iU = cVarB.u(serialDescriptor);
                            if (iU == -1) {
                                z = false;
                            } else if (iU == 0) {
                                str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                                i2 |= 1;
                            } else {
                                if (iU != 1) {
                                    throw new UnknownFieldException(iU);
                                }
                                str = (String) cVarB.y(serialDescriptor, 1, Y0.a, str);
                                i2 |= 2;
                            }
                        }
                        i = i2;
                        str2 = str3;
                    }
                    cVarB.c(serialDescriptor);
                    return new Item(i, str2, str, t0);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(Encoder encoder, Item value) {
                    Intrinsics.j(encoder, "encoder");
                    Intrinsics.j(value, "value");
                    SerialDescriptor serialDescriptor = descriptor;
                    d dVarB = encoder.b(serialDescriptor);
                    Item.c(value, dVarB, serialDescriptor);
                    dVarB.c(serialDescriptor);
                }

                public final KSerializer<?>[] childSerializers() {
                    Y0 y0 = Y0.a;
                    return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0)};
                }

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public Item() {
                String str = null;
                this(str, str, 3, (DefaultConstructorMarker) str);
            }

            @JvmStatic
            public static final /* synthetic */ void c(Item self, d output, SerialDescriptor serialDesc) {
                if (output.o(serialDesc, 0) || self.title != null) {
                    output.z(serialDesc, 0, Y0.a, self.title);
                }
                if (!output.o(serialDesc, 1) && self.thumbnail == null) {
                    return;
                }
                output.z(serialDesc, 1, Y0.a, self.thumbnail);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getThumbnail() {
                return this.thumbnail;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Item)) {
                    return false;
                }
                Item item = (Item) other;
                return Intrinsics.e(this.title, item.title) && Intrinsics.e(this.thumbnail, item.thumbnail);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.thumbnail;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "Item(title=" + this.title + ", thumbnail=" + this.thumbnail + ")";
            }

            public /* synthetic */ Item(int i, String str, String str2, T0 t0) {
                if ((i & 1) == 0) {
                    this.title = null;
                } else {
                    this.title = str;
                }
                if ((i & 2) == 0) {
                    this.thumbnail = null;
                } else {
                    this.thumbnail = str2;
                }
            }

            public Item(String str, String str2) {
                this.title = str;
                this.thumbnail = str2;
            }

            public /* synthetic */ Item(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Quiz.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Quiz;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Quiz;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Quiz;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Quiz> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("12", aVar, 6);
                j0.p("st", true);
                j0.p("qds", true);
                j0.p("cc", true);
                j0.p("tl", true);
                j0.p("contentMessage", true);
                j0.p("isUnknown", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Quiz deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                boolean zC;
                int i;
                List list;
                Integer num;
                Integer num2;
                String str;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                My0.c[] cVarArr = Quiz.j;
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    List list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                    X x = X.a;
                    Integer num3 = (Integer) cVarB.y(serialDescriptor, 2, x, (Object) null);
                    Integer num4 = (Integer) cVarB.y(serialDescriptor, 3, x, (Object) null);
                    String strH = cVarB.h(serialDescriptor, 4);
                    list = list2;
                    zC = cVarB.C(serialDescriptor, 5);
                    num2 = num4;
                    str = strH;
                    num = num3;
                    i = 63;
                } else {
                    boolean z = true;
                    iE = 0;
                    int i2 = 0;
                    List list3 = null;
                    Integer num5 = null;
                    Integer num6 = null;
                    String strH2 = null;
                    boolean zC2 = false;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        switch (iU) {
                            case -1:
                                z = false;
                                continue;
                            case 0:
                                iE = cVarB.e(serialDescriptor, 0);
                                i2 |= 1;
                                continue;
                            case 1:
                                list3 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list3);
                                i2 |= 2;
                                break;
                            case 2:
                                num5 = (Integer) cVarB.y(serialDescriptor, 2, X.a, num5);
                                i2 |= 4;
                                break;
                            case 3:
                                num6 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num6);
                                i2 |= 8;
                                break;
                            case 4:
                                strH2 = cVarB.h(serialDescriptor, 4);
                                i2 |= 16;
                                break;
                            case 5:
                                zC2 = cVarB.C(serialDescriptor, 5);
                                i2 |= 32;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    zC = zC2;
                    i = i2;
                    list = list3;
                    num = num5;
                    num2 = num6;
                    str = strH2;
                }
                int i3 = iE;
                cVarB.c(serialDescriptor);
                return new Quiz(i, i3, list, num, num2, str, zC, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Quiz value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Quiz.l(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?>[] kSerializerArr = Quiz.j;
                KSerializer<?> kSerializer = X.a;
                return new KSerializer[]{kSerializer, kSerializerArr[1], Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Y0.a, i.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Quiz() {
            this(0, 0, null, null, null, 31, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final /* synthetic */ void l(com.kakao.talk.db.model.PostObject.Quiz r7, Py0.d r8, kotlinx.serialization.descriptors.SerialDescriptor r9) {
            /*
                com.kakao.talk.db.model.PostObject.g(r7, r8, r9)
                kotlinx.serialization.KSerializer<java.lang.Object>[] r0 = com.kakao.talk.db.model.PostObject.Quiz.j
                r1 = 0
                boolean r2 = r8.o(r9, r1)
                if (r2 == 0) goto Ld
                goto L11
            Ld:
                int r2 = r7.subtype
                if (r2 == 0) goto L16
            L11:
                int r2 = r7.subtype
                r8.l(r9, r1, r2)
            L16:
                r2 = 1
                boolean r3 = r8.o(r9, r2)
                if (r3 == 0) goto L1e
                goto L2a
            L1e:
                java.util.List<com.kakao.talk.db.model.PostObject$QuizDetail> r3 = r7.quizDetails
                java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
                boolean r3 = kotlin.jvm.internal.Intrinsics.e(r3, r4)
                if (r3 != 0) goto L33
            L2a:
                r0 = r0[r2]
                My0.p r0 = (My0.p) r0
                java.util.List<com.kakao.talk.db.model.PostObject$QuizDetail> r3 = r7.quizDetails
                r8.B(r9, r2, r0, r3)
            L33:
                r0 = 2
                boolean r3 = r8.o(r9, r0)
                if (r3 == 0) goto L3b
                goto L3f
            L3b:
                java.lang.Integer r3 = r7.correctCount
                if (r3 == 0) goto L46
            L3f:
                Qy0.X r3 = Qy0.X.a
                java.lang.Integer r4 = r7.correctCount
                r8.z(r9, r0, r3, r4)
            L46:
                r3 = 3
                boolean r4 = r8.o(r9, r3)
                if (r4 == 0) goto L4e
                goto L52
            L4e:
                java.lang.Integer r4 = r7.timeLimit
                if (r4 == 0) goto L59
            L52:
                Qy0.X r4 = Qy0.X.a
                java.lang.Integer r5 = r7.timeLimit
                r8.z(r9, r3, r4, r5)
            L59:
                r4 = 4
                boolean r5 = r8.o(r9, r4)
                if (r5 == 0) goto L61
                goto L7d
            L61:
                java.lang.String r5 = r7.getContentMessage()
                java.util.List<com.kakao.talk.db.model.PostObject$QuizDetail> r6 = r7.quizDetails
                java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
                com.kakao.talk.db.model.PostObject$QuizDetail r6 = (com.kakao.talk.db.model.PostObject.QuizDetail) r6
                if (r6 == 0) goto L75
                java.lang.String r6 = r6.getTitle()
                if (r6 != 0) goto L77
            L75:
                java.lang.String r6 = ""
            L77:
                boolean r5 = kotlin.jvm.internal.Intrinsics.e(r5, r6)
                if (r5 != 0) goto L84
            L7d:
                java.lang.String r5 = r7.getContentMessage()
                r8.n(r9, r4, r5)
            L84:
                r4 = 5
                boolean r5 = r8.o(r9, r4)
                if (r5 == 0) goto L8c
                goto L9d
            L8c:
                boolean r5 = r7.getIsUnknown()
                int r6 = r7.subtype
                if (r6 == 0) goto L9b
                if (r6 == r2) goto L9b
                if (r6 == r0) goto L9b
                if (r6 == r3) goto L9b
                r1 = r2
            L9b:
                if (r5 == r1) goto La4
            L9d:
                boolean r7 = r7.getIsUnknown()
                r8.m(r9, r4, r7)
            La4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Quiz.l(com.kakao.talk.db.model.PostObject$Quiz, Py0.d, kotlinx.serialization.descriptors.SerialDescriptor):void");
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Quiz)) {
                return false;
            }
            Quiz quiz = (Quiz) other;
            return this.type == quiz.type && this.subtype == quiz.subtype && Intrinsics.e(this.quizDetails, quiz.quizDetails) && Intrinsics.e(this.correctCount, quiz.correctCount) && Intrinsics.e(this.timeLimit, quiz.timeLimit);
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getIsUnknown() {
            return this.isUnknown;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.subtype)) * 31) + this.quizDetails.hashCode()) * 31;
            Integer num = this.correctCount;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.timeLimit;
            return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        }

        public final List<QuizDetail> i() {
            return this.quizDetails;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getSubtype() {
            return this.subtype;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final Integer getTimeLimit() {
            return this.timeLimit;
        }

        public String toString() {
            return "Quiz(type=" + this.type + ", subtype=" + this.subtype + ", quizDetails=" + this.quizDetails + ", correctCount=" + this.correctCount + ", timeLimit=" + this.timeLimit + ")";
        }

        public /* synthetic */ Quiz(int i2, int i3, List list, Integer num, Integer num2, String str, boolean z, T0 t0) {
            String title;
            super(i2, t0);
            this.type = 12;
            boolean z2 = false;
            if ((i2 & 1) == 0) {
                this.subtype = 0;
            } else {
                this.subtype = i3;
            }
            if ((i2 & 2) == 0) {
                this.quizDetails = CollectionsKt.emptyList();
            } else {
                this.quizDetails = list;
            }
            if ((i2 & 4) == 0) {
                this.correctCount = null;
            } else {
                this.correctCount = num;
            }
            if ((i2 & 8) == 0) {
                this.timeLimit = null;
            } else {
                this.timeLimit = num2;
            }
            if ((i2 & 16) == 0) {
                QuizDetail quizDetail = (QuizDetail) CollectionsKt.firstOrNull(this.quizDetails);
                this.contentMessage = (quizDetail == null || (title = quizDetail.getTitle()) == null) ? "" : title;
            } else {
                this.contentMessage = str;
            }
            if ((i2 & 32) != 0) {
                this.isUnknown = z;
                return;
            }
            int i4 = this.subtype;
            if (i4 != 0 && i4 != 1 && i4 != 2 && i4 != 3) {
                z2 = true;
            }
            this.isUnknown = z2;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
        public /* synthetic */ Quiz(int r2, int r3, java.util.List r4, java.lang.Integer r5, java.lang.Integer r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                if (r8 == 0) goto L6
                r2 = 12
            L6:
                r8 = r7 & 2
                if (r8 == 0) goto Lb
                r3 = 0
            Lb:
                r8 = r7 & 4
                if (r8 == 0) goto L13
                java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            L13:
                r8 = r7 & 8
                r0 = 0
                if (r8 == 0) goto L19
                r5 = r0
            L19:
                r7 = r7 & 16
                if (r7 == 0) goto L24
                r8 = r0
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L2a
            L24:
                r8 = r6
                r7 = r5
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L2a:
                r3.<init>(r4, r5, r6, r7, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Quiz.<init>(int, int, java.util.List, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Quiz(int r2, int r3, java.util.List<com.kakao.talk.db.model.PostObject.QuizDetail> r4, java.lang.Integer r5, java.lang.Integer r6) {
            /*
                r1 = this;
                java.lang.String r0 = "quizDetails"
                kotlin.jvm.internal.Intrinsics.j(r4, r0)
                r0 = 0
                r1.<init>(r0)
                r1.type = r2
                r1.subtype = r3
                r1.quizDetails = r4
                r1.correctCount = r5
                r1.timeLimit = r6
                java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r4)
                com.kakao.talk.db.model.PostObject$QuizDetail r2 = (com.kakao.talk.db.model.PostObject.QuizDetail) r2
                if (r2 == 0) goto L21
                java.lang.String r2 = r2.getTitle()
                if (r2 != 0) goto L23
            L21:
                java.lang.String r2 = ""
            L23:
                r1.contentMessage = r2
                if (r3 == 0) goto L31
                r2 = 1
                if (r3 == r2) goto L31
                r4 = 2
                if (r3 == r4) goto L31
                r4 = 3
                if (r3 == r4) goto L31
                goto L32
            L31:
                r2 = 0
            L32:
                r1.isUnknown = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Quiz.<init>(int, int, java.util.List, java.lang.Integer, java.lang.Integer):void");
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002\u001f.B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010#\u001a\u0004\b&\u0010'R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010)\u0012\u0004\b-\u0010#\u001a\u0004\b$\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$QuizDetail;", "", "", "title", "", "Lcom/kakao/talk/db/model/PostObject$Quiz$Item;", "items", "", "correctCount", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/Integer;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/db/model/PostObject$QuizDetail;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "getTitle$annotations", "()V", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "getItems$annotations", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setCorrectCount", "(Ljava/lang/Integer;)V", "getCorrectCount$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class QuizDetail {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int d = 8;

        @JvmField
        public static final KSerializer<Object>[] e = {null, new Qy0.f<>(Quiz.Item.a.a), null};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Quiz.Item> items;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public Integer correctCount;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$QuizDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$QuizDetail;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<QuizDetail> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.QuizDetail.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$QuizDetail;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$QuizDetail;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$QuizDetail;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<QuizDetail> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.db.model.PostObject.QuizDetail", aVar, 3);
                j0.p("tt", true);
                j0.p("its", true);
                j0.p("cc", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final QuizDetail deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                List list;
                Integer num;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                My0.c[] cVarArr = QuizDetail.e;
                String str2 = null;
                if (cVarB.i()) {
                    String str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, (Object) null);
                    list = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                    str = str3;
                    num = (Integer) cVarB.y(serialDescriptor, 2, X.a, (Object) null);
                    i = 7;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    List list2 = null;
                    Integer num2 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str2 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str2);
                            i2 |= 1;
                        } else if (iU == 1) {
                            list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list2);
                            i2 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            num2 = (Integer) cVarB.y(serialDescriptor, 2, X.a, num2);
                            i2 |= 4;
                        }
                    }
                    i = i2;
                    str = str2;
                    list = list2;
                    num = num2;
                }
                cVarB.c(serialDescriptor);
                return new QuizDetail(i, str, list, num, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, QuizDetail value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                QuizDetail.e(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{Ny0.a.u(Y0.a), QuizDetail.e[1], Ny0.a.u(X.a)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public QuizDetail() {
            this((String) null, (List) null, (Integer) null, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void e(QuizDetail self, d output, SerialDescriptor serialDesc) {
            p[] pVarArr = e;
            if (output.o(serialDesc, 0) || self.title != null) {
                output.z(serialDesc, 0, Y0.a, self.title);
            }
            if (output.o(serialDesc, 1) || !Intrinsics.e(self.items, CollectionsKt.emptyList())) {
                output.B(serialDesc, 1, pVarArr[1], self.items);
            }
            if (!output.o(serialDesc, 2) && self.correctCount == null) {
                return;
            }
            output.z(serialDesc, 2, X.a, self.correctCount);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getCorrectCount() {
            return this.correctCount;
        }

        public final List<Quiz.Item> c() {
            return this.items;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuizDetail)) {
                return false;
            }
            QuizDetail quizDetail = (QuizDetail) other;
            return Intrinsics.e(this.title, quizDetail.title) && Intrinsics.e(this.items, quizDetail.items) && Intrinsics.e(this.correctCount, quizDetail.correctCount);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.items.hashCode()) * 31;
            Integer num = this.correctCount;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "QuizDetail(title=" + this.title + ", items=" + this.items + ", correctCount=" + this.correctCount + ")";
        }

        public /* synthetic */ QuizDetail(int i, String str, List list, Integer num, T0 t0) {
            if ((i & 1) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 2) == 0) {
                this.items = CollectionsKt.emptyList();
            } else {
                this.items = list;
            }
            if ((i & 4) == 0) {
                this.correctCount = null;
            } else {
                this.correctCount = num;
            }
        }

        public QuizDetail(String str, List<Quiz.Item> list, Integer num) {
            Intrinsics.j(list, "items");
            this.title = str;
            this.items = list;
            this.correctCount = num;
        }

        public /* synthetic */ QuizDetail(String str, List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("8")
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b%\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002>?Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBo\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001f\u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010!R*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010#\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010.\u0012\u0004\b1\u0010#\u001a\u0004\b/\u00100R\"\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010.\u0012\u0004\b4\u0010#\u001a\u0004\b3\u00100R\"\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010.\u0012\u0004\b7\u0010#\u001a\u0004\b6\u00100R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u0010(\u0012\u0004\b9\u0010#\u001a\u0004\b8\u0010*R \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b=\u0010#\u001a\u0004\b:\u0010<R\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010;\u001a\u0004\b2\u0010<R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b'\u0010*¨\u0006@"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Schedule;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "subtype", "", "title", "Ljava/util/Date;", "startAt", "endAt", "alarmAt", "location", "", "allDay", "<init>", "(IILjava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Z)V", "seen0", "isUnknown", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZZLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "o", "(Lcom/kakao/talk/db/model/PostObject$Schedule;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "b", "I", "e", "()I", "getType$annotations", "()V", "c", "m", "getSubtype$annotations", "d", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getTitle$annotations", "Ljava/util/Date;", "l", "()Ljava/util/Date;", "getStartAt$annotations", "f", "j", "getEndAt$annotations", "g", "h", "getAlarmAt$annotations", "k", "getLocation$annotations", "i", "Z", "()Z", "getAllDay$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class Schedule extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int l = 8;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int subtype;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Date startAt;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Date endAt;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Date alarmAt;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String location;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean allDay;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean isUnknown;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Schedule$Companion;", "", "<init>", "()V", "SUBTYPE_NONE", "", "SUBTYPE_CREATED", "SUBTYPE_UPDATED", "SUBTYPE_CANCELLED", "SUBTYPE_ALARM", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Schedule;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Schedule> serializer() {
                return a.a;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Schedule.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Schedule;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Schedule;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Schedule;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Schedule> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("8", aVar, 9);
                j0.p("st", true);
                j0.p("tt", true);
                j0.p("stAt", true);
                j0.p("edAt", true);
                j0.p("alAt", true);
                j0.p("loc", true);
                j0.p("a", true);
                j0.p("isUnknown", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Schedule deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                String str;
                String str2;
                Date date;
                Date date2;
                Date date3;
                boolean zC;
                boolean z;
                int i;
                String str3;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                int i2 = 7;
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    Y0 y0 = Y0.a;
                    String str4 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    C2621S0 c2621s0 = C2621S0.a;
                    Date date4 = (Date) cVarB.y(serialDescriptor, 2, c2621s0, (Object) null);
                    Date date5 = (Date) cVarB.y(serialDescriptor, 3, c2621s0, (Object) null);
                    Date date6 = (Date) cVarB.y(serialDescriptor, 4, c2621s0, (Object) null);
                    String str5 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                    boolean zBooleanValue = ((Boolean) cVarB.s(serialDescriptor, 6, C2551l.a, Boolean.FALSE)).booleanValue();
                    zC = cVarB.C(serialDescriptor, 7);
                    z = zBooleanValue;
                    str = str5;
                    date2 = date5;
                    str2 = (String) cVarB.y(serialDescriptor, 8, y0, (Object) null);
                    date = date6;
                    date3 = date4;
                    str3 = str4;
                    i = 511;
                } else {
                    boolean z2 = true;
                    iE = 0;
                    boolean zBooleanValue2 = false;
                    int i3 = 0;
                    String str6 = null;
                    String str7 = null;
                    Date date7 = null;
                    Date date8 = null;
                    String str8 = null;
                    boolean zC2 = false;
                    Date date9 = null;
                    while (z2) {
                        int iU = cVarB.u(serialDescriptor);
                        switch (iU) {
                            case -1:
                                z2 = false;
                                break;
                            case 0:
                                iE = cVarB.e(serialDescriptor, 0);
                                i3 |= 1;
                                i2 = 7;
                                break;
                            case 1:
                                str8 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str8);
                                i3 |= 2;
                                i2 = 7;
                                break;
                            case 2:
                                date9 = (Date) cVarB.y(serialDescriptor, 2, C2621S0.a, date9);
                                i3 |= 4;
                                i2 = 7;
                                break;
                            case 3:
                                date8 = (Date) cVarB.y(serialDescriptor, 3, C2621S0.a, date8);
                                i3 |= 8;
                                i2 = 7;
                                break;
                            case 4:
                                date7 = (Date) cVarB.y(serialDescriptor, 4, C2621S0.a, date7);
                                i3 |= 16;
                                i2 = 7;
                                break;
                            case 5:
                                str6 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str6);
                                i3 |= 32;
                                i2 = 7;
                                break;
                            case 6:
                                zBooleanValue2 = ((Boolean) cVarB.s(serialDescriptor, 6, C2551l.a, Boolean.valueOf(zBooleanValue2))).booleanValue();
                                i3 |= 64;
                                break;
                            case 7:
                                zC2 = cVarB.C(serialDescriptor, i2);
                                i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                                break;
                            case 8:
                                str7 = (String) cVarB.y(serialDescriptor, 8, Y0.a, str7);
                                i3 |= 256;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    str = str6;
                    str2 = str7;
                    date = date7;
                    date2 = date8;
                    date3 = date9;
                    zC = zC2;
                    z = zBooleanValue2;
                    i = i3;
                    str3 = str8;
                }
                int i4 = iE;
                cVarB.c(serialDescriptor);
                return new Schedule(i, i4, str3, date3, date2, date, str, z, zC, str2, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Schedule value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Schedule.o(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                KSerializer<?> kSerializerU = Ny0.a.u(y0);
                C2621S0 c2621s0 = C2621S0.a;
                return new KSerializer[]{X.a, kSerializerU, Ny0.a.u(c2621s0), Ny0.a.u(c2621s0), Ny0.a.u(c2621s0), Ny0.a.u(y0), C2551l.a, i.a, Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Schedule() {
            this(0, 0, null, null, null, null, null, false, 255, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final /* synthetic */ void o(com.kakao.talk.db.model.PostObject.Schedule r8, Py0.d r9, kotlinx.serialization.descriptors.SerialDescriptor r10) {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Schedule.o(com.kakao.talk.db.model.PostObject$Schedule, Py0.d, kotlinx.serialization.descriptors.SerialDescriptor):void");
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getIsUnknown() {
            return this.isUnknown;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Date getAlarmAt() {
            return this.alarmAt;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getAllDay() {
            return this.allDay;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Date getEndAt() {
            return this.endAt;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Date getStartAt() {
            return this.startAt;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final int getSubtype() {
            return this.subtype;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ Schedule(int i, int i2, String str, Date date, Date date2, Date date3, String str2, boolean z, boolean z2, String str3, T0 t0) {
            super(i, t0);
            this.type = 8;
            boolean z3 = false;
            if ((i & 1) == 0) {
                this.subtype = 0;
            } else {
                this.subtype = i2;
            }
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 4) == 0) {
                this.startAt = null;
            } else {
                this.startAt = date;
            }
            if ((i & 8) == 0) {
                this.endAt = null;
            } else {
                this.endAt = date2;
            }
            if ((i & 16) == 0) {
                this.alarmAt = null;
            } else {
                this.alarmAt = date3;
            }
            if ((i & 32) == 0) {
                this.location = null;
            } else {
                this.location = str2;
            }
            if ((i & 64) == 0) {
                this.allDay = false;
            } else {
                this.allDay = z;
            }
            if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
                int i3 = this.subtype;
                if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
                    z3 = true;
                }
                this.isUnknown = z3;
            } else {
                this.isUnknown = z2;
            }
            if ((i & 256) == 0) {
                this.contentMessage = this.title;
            } else {
                this.contentMessage = str3;
            }
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
            	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
            	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
            	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
            	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
            */
        public /* synthetic */ Schedule(int r3, int r4, java.lang.String r5, java.util.Date r6, java.util.Date r7, java.util.Date r8, java.lang.String r9, boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            /*
                r2 = this;
                r12 = r11 & 1
                if (r12 == 0) goto L6
                r3 = 8
            L6:
                r12 = r11 & 2
                r0 = 0
                if (r12 == 0) goto Lc
                r4 = r0
            Lc:
                r12 = r11 & 4
                r1 = 0
                if (r12 == 0) goto L12
                r5 = r1
            L12:
                r12 = r11 & 8
                if (r12 == 0) goto L17
                r6 = r1
            L17:
                r12 = r11 & 16
                if (r12 == 0) goto L1c
                r7 = r1
            L1c:
                r12 = r11 & 32
                if (r12 == 0) goto L21
                r8 = r1
            L21:
                r12 = r11 & 64
                if (r12 == 0) goto L26
                r9 = r1
            L26:
                r11 = r11 & 128(0x80, float:1.8E-43)
                if (r11 == 0) goto L34
                r12 = r0
                r10 = r8
                r11 = r9
                r8 = r6
                r9 = r7
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                goto L3d
            L34:
                r12 = r10
                r11 = r9
                r9 = r7
                r10 = r8
                r7 = r5
                r8 = r6
                r5 = r3
                r6 = r4
                r4 = r2
            L3d:
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Schedule.<init>(int, int, java.lang.String, java.util.Date, java.util.Date, java.util.Date, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Schedule(int r2, int r3, java.lang.String r4, java.util.Date r5, java.util.Date r6, java.util.Date r7, java.lang.String r8, boolean r9) {
            /*
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.type = r2
                r1.subtype = r3
                r1.title = r4
                r1.startAt = r5
                r1.endAt = r6
                r1.alarmAt = r7
                r1.location = r8
                r1.allDay = r9
                if (r3 == 0) goto L23
                r2 = 1
                if (r3 == r2) goto L23
                r5 = 2
                if (r3 == r5) goto L23
                r5 = 3
                if (r3 == r5) goto L23
                r5 = 4
                if (r3 == r5) goto L23
                goto L24
            L23:
                r2 = 0
            L24:
                r1.isUnknown = r2
                r1.contentMessage = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.PostObject.Schedule.<init>(int, int, java.lang.String, java.util.Date, java.util.Date, java.util.Date, java.lang.String, boolean):void");
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("10")
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010#\u001a\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\u0017¨\u0006-"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Scrap;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "Lcom/kakao/talk/moim/model/Scrap;", "scrap", "<init>", "(ILcom/kakao/talk/moim/model/Scrap;)V", "seen0", "", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/moim/model/Scrap;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/db/model/PostObject$Scrap;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "Lcom/kakao/talk/moim/model/Scrap;", "h", "()Lcom/kakao/talk/moim/model/Scrap;", "getScrap$annotations", "d", "Ljava/lang/String;", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Scrap extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int e = 8;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final com.kakao.talk.moim.model.Scrap scrap;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Scrap$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Scrap;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<Scrap> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Scrap.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Scrap;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Scrap;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Scrap;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Scrap> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("10", aVar, 2);
                j0.p("ct", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Scrap deserialize(Decoder decoder) throws UnknownFieldException {
                com.kakao.talk.moim.model.Scrap scrap;
                String str;
                int i;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    scrap = (com.kakao.talk.moim.model.Scrap) cVarB.y(serialDescriptor, 0, C2550k.a, (Object) null);
                    str = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    scrap = null;
                    String str2 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            scrap = (com.kakao.talk.moim.model.Scrap) cVarB.y(serialDescriptor, 0, C2550k.a, scrap);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            str2 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str2);
                            i2 |= 2;
                        }
                    }
                    str = str2;
                    i = i2;
                }
                cVarB.c(serialDescriptor);
                return new Scrap(i, scrap, str, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Scrap value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Scrap.i(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{Ny0.a.u(C2550k.a), Ny0.a.u(Y0.a)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Scrap() {
            com.kakao.talk.moim.model.Scrap scrap = null;
            this(0, scrap, 3, (DefaultConstructorMarker) scrap);
        }

        @JvmStatic
        public static final /* synthetic */ void i(Scrap self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            if (output.o(serialDesc, 0) || self.scrap != null) {
                output.z(serialDesc, 0, C2550k.a, self.scrap);
            }
            if (!output.o(serialDesc, 1)) {
                String contentMessage = self.getContentMessage();
                com.kakao.talk.moim.model.Scrap scrap = self.scrap;
                if (Intrinsics.e(contentMessage, scrap != null ? scrap.D : null)) {
                    return;
                }
            }
            output.z(serialDesc, 1, Y0.a, self.getContentMessage());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scrap)) {
                return false;
            }
            Scrap scrap = (Scrap) other;
            return this.type == scrap.type && Intrinsics.e(this.scrap, scrap.scrap);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final com.kakao.talk.moim.model.Scrap getScrap() {
            return this.scrap;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.type) * 31;
            com.kakao.talk.moim.model.Scrap scrap = this.scrap;
            return iHashCode + (scrap == null ? 0 : scrap.hashCode());
        }

        public String toString() {
            return "Scrap(type=" + this.type + ", scrap=" + this.scrap + ")";
        }

        public /* synthetic */ Scrap(int i, com.kakao.talk.moim.model.Scrap scrap, String str, T0 t0) {
            super(i, t0);
            this.type = 10;
            if ((i & 1) == 0) {
                this.scrap = null;
            } else {
                this.scrap = scrap;
            }
            if ((i & 2) != 0) {
                this.contentMessage = str;
            } else {
                com.kakao.talk.moim.model.Scrap scrap2 = this.scrap;
                this.contentMessage = scrap2 != null ? scrap2.D : null;
            }
        }

        public /* synthetic */ Scrap(int i, com.kakao.talk.moim.model.Scrap scrap, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 10 : i, (i2 & 2) != 0 ? null : scrap);
        }

        public Scrap(int i, com.kakao.talk.moim.model.Scrap scrap) {
            super(null);
            this.type = i;
            this.scrap = scrap;
            this.contentMessage = scrap != null ? scrap.D : null;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("4")
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010#\u001a\u0004\b&\u0010'R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\u0017¨\u0006-"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Sticon;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "Lcom/kakao/talk/moim/model/Emoticon;", "emoticon", "<init>", "(ILcom/kakao/talk/moim/model/Emoticon;)V", "seen0", "", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/moim/model/Emoticon;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/db/model/PostObject$Sticon;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "Lcom/kakao/talk/moim/model/Emoticon;", "h", "()Lcom/kakao/talk/moim/model/Emoticon;", "getEmoticon$annotations", "d", "Ljava/lang/String;", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Sticon extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int e = 8;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Emoticon emoticon;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Sticon$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Sticon;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<Sticon> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Sticon.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Sticon;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Sticon;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Sticon;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Sticon> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("4", aVar, 2);
                j0.p("ct", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Sticon deserialize(Decoder decoder) throws UnknownFieldException {
                Emoticon emoticon;
                String strH;
                int i;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    emoticon = (Emoticon) cVarB.y(serialDescriptor, 0, C2548i.a, (Object) null);
                    strH = cVarB.h(serialDescriptor, 1);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    emoticon = null;
                    String strH2 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            emoticon = (Emoticon) cVarB.y(serialDescriptor, 0, C2548i.a, emoticon);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            strH2 = cVarB.h(serialDescriptor, 1);
                            i2 |= 2;
                        }
                    }
                    strH = strH2;
                    i = i2;
                }
                cVarB.c(serialDescriptor);
                return new Sticon(i, emoticon, strH, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Sticon value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Sticon.i(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{Ny0.a.u(C2548i.a), Y0.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Sticon() {
            Emoticon emoticon = null;
            this(0, emoticon, 3, (DefaultConstructorMarker) emoticon);
        }

        @JvmStatic
        public static final /* synthetic */ void i(Sticon self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            if (output.o(serialDesc, 0) || self.emoticon != null) {
                output.z(serialDesc, 0, C2548i.a, self.emoticon);
            }
            if (!output.o(serialDesc, 1)) {
                String contentMessage = self.getContentMessage();
                String string = App.I.a().getString(2132020619);
                Intrinsics.i(string, "getString(...)");
                if (Intrinsics.e(contentMessage, string)) {
                    return;
                }
            }
            output.n(serialDesc, 1, self.getContentMessage());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Sticon)) {
                return false;
            }
            Sticon sticon = (Sticon) other;
            return this.type == sticon.type && Intrinsics.e(this.emoticon, sticon.emoticon);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Emoticon getEmoticon() {
            return this.emoticon;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.type) * 31;
            Emoticon emoticon = this.emoticon;
            return iHashCode + (emoticon == null ? 0 : emoticon.hashCode());
        }

        public String toString() {
            return "Sticon(type=" + this.type + ", emoticon=" + this.emoticon + ")";
        }

        public /* synthetic */ Sticon(int i, Emoticon emoticon, String str, T0 t0) {
            super(i, t0);
            this.type = 4;
            this.emoticon = (i & 1) == 0 ? null : emoticon;
            if ((i & 2) != 0) {
                this.contentMessage = str;
                return;
            }
            String string = App.I.a().getString(2132020619);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }

        public /* synthetic */ Sticon(int i, Emoticon emoticon, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 4 : i, (i2 & 2) != 0 ? null : emoticon);
        }

        public Sticon(int i, Emoticon emoticon) {
            super(null);
            this.type = i;
            this.emoticon = emoticon;
            String string = App.I.a().getString(2132020619);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("1")
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB5\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010$\u001a\u0004\b'\u0010\u0018R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010$\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Text;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "", "content", "", "Lcom/kakao/talk/moim/model/PostContent$Element;", "postContent", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "j", "(Lcom/kakao/talk/db/model/PostObject$Text;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "Ljava/lang/String;", "h", "getContent$annotations", "d", "Ljava/util/List;", "i", "()Ljava/util/List;", "getPostContent$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Text extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int e = 8;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String content;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<PostContent.Element> postContent;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Text$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Text;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<Text> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Text.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Text;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Text;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Text;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Text> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            /* JADX INFO: renamed from: com.kakao.talk.db.model.PostObject$Text$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PostObject.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0303a implements Ry0.f {
                public final /* synthetic */ String a;

                public C0303a(String str) {
                    Intrinsics.j(str, "discriminator");
                    this.a = str;
                }

                public final /* synthetic */ Class annotationType() {
                    return Ry0.f.class;
                }

                public final /* synthetic */ String discriminator() {
                    return this.a;
                }

                public final boolean equals(Object obj) {
                    return (obj instanceof Ry0.f) && Intrinsics.e(discriminator(), ((Ry0.f) obj).discriminator());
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
                J0 j0 = new J0("1", aVar, 2);
                j0.p("ct", true);
                j0.p("jct", true);
                j0.x(new C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Text deserialize(Decoder decoder) throws UnknownFieldException {
                String str;
                List list;
                int i;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    str = (String) cVarB.y(serialDescriptor, 0, Y0.a, (Object) null);
                    list = (List) cVarB.s(serialDescriptor, 1, C2546g.a, (Object) null);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    str = null;
                    List list2 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str = (String) cVarB.y(serialDescriptor, 0, Y0.a, str);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            list2 = (List) cVarB.s(serialDescriptor, 1, C2546g.a, list2);
                            i2 |= 2;
                        }
                    }
                    list = list2;
                    i = i2;
                }
                cVarB.c(serialDescriptor);
                return new Text(i, str, list, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Text value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Text.j(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{Ny0.a.u(Y0.a), C2546g.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Text() {
            this(0, null, null, 7, null);
        }

        @JvmStatic
        public static final /* synthetic */ void j(Text self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            if (output.o(serialDesc, 0) || self.content != null) {
                output.z(serialDesc, 0, Y0.a, self.content);
            }
            if (!output.o(serialDesc, 1) && Intrinsics.e(self.postContent, CollectionsKt.emptyList())) {
                return;
            }
            output.B(serialDesc, 1, C2546g.a, self.postContent);
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return this.type == text.type && Intrinsics.e(this.content, text.content) && Intrinsics.e(this.postContent, text.postContent);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.type) * 31;
            String str = this.content;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.postContent.hashCode();
        }

        public final List<PostContent.Element> i() {
            return this.postContent;
        }

        public String toString() {
            return "Text(type=" + this.type + ", content=" + this.content + ", postContent=" + this.postContent + ")";
        }

        public /* synthetic */ Text(int i, String str, List list, T0 t0) {
            super(i, t0);
            this.type = 1;
            this.content = (i & 1) == 0 ? null : str;
            if ((i & 2) == 0) {
                this.postContent = CollectionsKt.emptyList();
            } else {
                this.postContent = list;
            }
        }

        public /* synthetic */ Text(int i, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(int i, String str, List<? extends PostContent.Element> list) {
            super(null);
            Intrinsics.j(list, "postContent");
            this.type = i;
            this.content = str;
            this.postContent = list;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Unknown;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "<init>", "(I)V", "seen0", "", "isUnknown", "LQy0/T0;", "serializationConstructorMarker", "(IZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/db/model/PostObject$Unknown;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "b", "I", "e", "()I", "getType$annotations", "()V", "c", "Z", "f", "()Z", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class Unknown extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean isUnknown;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Unknown$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Unknown;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<Unknown> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Unknown.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Unknown;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Unknown;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Unknown;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Unknown> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.db.model.PostObject.Unknown", aVar, 1);
                j0.p("isUnknown", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Unknown deserialize(Decoder decoder) throws UnknownFieldException {
                boolean zC;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                int i = 1;
                if (cVarB.i()) {
                    zC = cVarB.C(serialDescriptor, 0);
                } else {
                    boolean z = true;
                    zC = false;
                    int i2 = 0;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else {
                            if (iU != 0) {
                                throw new UnknownFieldException(iU);
                            }
                            zC = cVarB.C(serialDescriptor, 0);
                            i2 = 1;
                        }
                    }
                    i = i2;
                }
                cVarB.c(serialDescriptor);
                return new Unknown(i, zC, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Unknown value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Unknown.h(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{i.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public Unknown() {
            this(0, 1, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void h(Unknown self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            if (!output.o(serialDesc, 0) && self.getIsUnknown()) {
                return;
            }
            output.m(serialDesc, 0, self.getIsUnknown());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getIsUnknown() {
            return this.isUnknown;
        }

        public /* synthetic */ Unknown(int i, boolean z, T0 t0) {
            super(i, t0);
            this.type = -1;
            if ((i & 1) == 0) {
                this.isUnknown = true;
            } else {
                this.isUnknown = z;
            }
        }

        public /* synthetic */ Unknown(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? -1 : i);
        }

        public Unknown(int i) {
            super(null);
            this.type = i;
            this.isUnknown = true;
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002\u001c!B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001e¨\u0006\""}, d2 = {"Lcom/kakao/talk/db/model/PostObject$User;", "", "", "id", "<init>", "(J)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/db/model/PostObject$User;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "getId$annotations", "()V", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class User {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$User$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$User;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<User> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.User.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$User;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$User;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$User;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<User> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.db.model.PostObject.User", aVar, 1);
                j0.p("id", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final User deserialize(Decoder decoder) throws UnknownFieldException {
                long jD;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                int i = 1;
                if (cVarB.i()) {
                    jD = cVarB.d(serialDescriptor, 0);
                } else {
                    long jD2 = 0;
                    boolean z = true;
                    int i2 = 0;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else {
                            if (iU != 0) {
                                throw new UnknownFieldException(iU);
                            }
                            jD2 = cVarB.d(serialDescriptor, 0);
                            i2 = 1;
                        }
                    }
                    jD = jD2;
                    i = i2;
                }
                cVarB.c(serialDescriptor);
                return new User(i, jD, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, User value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                User.b(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                return new KSerializer[]{i0.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public User() {
            this(0L, 1, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void b(User self, d output, SerialDescriptor serialDesc) {
            if (!output.o(serialDesc, 0) && self.id == 0) {
                return;
            }
            output.s(serialDesc, 0, self.id);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof User) && this.id == ((User) other).id;
        }

        public int hashCode() {
            return Long.hashCode(this.id);
        }

        public String toString() {
            return "User(id=" + this.id + ")";
        }

        public /* synthetic */ User(int i, long j, T0 t0) {
            if ((i & 1) == 0) {
                this.id = 0L;
            } else {
                this.id = j;
            }
        }

        public User(long j) {
            this.id = j;
        }

        public /* synthetic */ User(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j);
        }
    }

    /* JADX INFO: compiled from: PostObject.kt */
    @n("6")
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b&\u0010\"\u001a\u0004\b%\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b'\u0010\u0016¨\u0006*"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Video;", "Lcom/kakao/talk/db/model/PostObject;", "", "type", "", "thumbnail", "<init>", "(ILjava/lang/String;)V", "seen0", "contentMessage", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/db/model/PostObject$Video;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "I", "e", "getType$annotations", "()V", "c", "Ljava/lang/String;", "h", "getThumbnail$annotations", "d", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Video extends PostObject {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String thumbnail;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String contentMessage;

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/PostObject$Video$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/PostObject$Video;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<Video> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: PostObject.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/db/model/PostObject.Video.$serializer", "LQy0/N;", "Lcom/kakao/talk/db/model/PostObject$Video;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/db/model/PostObject$Video;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/db/model/PostObject$Video;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Video> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("6", aVar, 2);
                j0.p("th", true);
                j0.p("contentMessage", true);
                j0.x(new Text.a.C0303a("t"));
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Video deserialize(Decoder decoder) throws UnknownFieldException {
                String str;
                String strH;
                int i;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    str = (String) cVarB.y(serialDescriptor, 0, Y0.a, (Object) null);
                    strH = cVarB.h(serialDescriptor, 1);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    str = null;
                    String strH2 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str = (String) cVarB.y(serialDescriptor, 0, Y0.a, str);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            strH2 = cVarB.h(serialDescriptor, 1);
                            i2 |= 2;
                        }
                    }
                    strH = strH2;
                    i = i2;
                }
                cVarB.c(serialDescriptor);
                return new Video(i, str, strH, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Video value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Video.i(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializer = Y0.a;
                return new KSerializer[]{Ny0.a.u(kSerializer), kSerializer};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Video() {
            String str = null;
            this(0, str, 3, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void i(Video self, d output, SerialDescriptor serialDesc) {
            PostObject.g(self, output, serialDesc);
            if (output.o(serialDesc, 0) || self.thumbnail != null) {
                output.z(serialDesc, 0, Y0.a, self.thumbnail);
            }
            if (!output.o(serialDesc, 1)) {
                String contentMessage = self.getContentMessage();
                String string = App.I.a().getString(2132024401);
                Intrinsics.i(string, "getString(...)");
                if (Intrinsics.e(contentMessage, string)) {
                    return;
                }
            }
            output.n(serialDesc, 1, self.getContentMessage());
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getContentMessage() {
            return this.contentMessage;
        }

        @Override // com.kakao.talk.db.model.PostObject
        /* JADX INFO: renamed from: e, reason: from getter */
        public int getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Video)) {
                return false;
            }
            Video video = (Video) other;
            return this.type == video.type && Intrinsics.e(this.thumbnail, video.thumbnail);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getThumbnail() {
            return this.thumbnail;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.type) * 31;
            String str = this.thumbnail;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Video(type=" + this.type + ", thumbnail=" + this.thumbnail + ")";
        }

        public /* synthetic */ Video(int i, String str, String str2, T0 t0) {
            super(i, t0);
            this.type = 6;
            this.thumbnail = (i & 1) == 0 ? null : str;
            if ((i & 2) != 0) {
                this.contentMessage = str2;
                return;
            }
            String string = App.I.a().getString(2132024401);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }

        public /* synthetic */ Video(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 6 : i, (i2 & 2) != 0 ? null : str);
        }

        public Video(int i, String str) {
            super(null);
            this.type = i;
            this.thumbnail = str;
            String string = App.I.a().getString(2132024401);
            Intrinsics.i(string, "getString(...)");
            this.contentMessage = string;
        }
    }

    public /* synthetic */ PostObject(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ KSerializer b() {
        return new My0.l("com.kakao.talk.db.model.PostObject", Reflection.c(PostObject.class), new KClass[]{Reflection.c(Button.class), Reflection.c(File.class), Reflection.c(Header.class), Reflection.c(Image.class), Reflection.c(Poll.class), Reflection.c(Polls.class), Reflection.c(Quiz.class), Reflection.c(Schedule.class), Reflection.c(Scrap.class), Reflection.c(Sticon.class), Reflection.c(Text.class), Reflection.c(Unknown.class), Reflection.c(Video.class)}, new KSerializer[]{Button.a.a, File.a.a, Header.a.a, Image.a.a, Poll.a.a, Polls.a.a, Quiz.a.a, Schedule.a.a, Scrap.a.a, Sticon.a.a, Text.a.a, Unknown.a.a, Video.a.a}, new Annotation[]{new Text.a.C0303a("t")});
    }

    /* JADX INFO: renamed from: d */
    public String getContentMessage() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public abstract int getType();

    /* JADX INFO: renamed from: f */
    public boolean getIsUnknown() {
        return false;
    }

    public PostObject() {
    }

    public /* synthetic */ PostObject(int i, T0 t0) {
    }

    @JvmStatic
    public static final /* synthetic */ void g(PostObject self, d output, SerialDescriptor serialDesc) {
    }
}
