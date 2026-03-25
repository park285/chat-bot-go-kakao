package com.kakao.talk.bubble.alimtalk.model.component;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: TextItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0003+* B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010!\u0012\u0004\b%\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0005R\u0013\u0010(\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b'\u0010\u0018R\u0013\u0010)\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b \u0010\u0018¨\u0006,"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;", "", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;", "titleDesc", "<init>", "(Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "f", "()Z", "", "c", "()Ljava/lang/String;", "b", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;", "e", "()Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;", "setTitleDesc", "getTitleDesc$annotations", "()V", "d", "title", "description", "Companion", "TitleDesc", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int b = 8;
    public static final int c = 1300;
    public static final int d = 540;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public TitleDesc titleDesc;

    /* JADX INFO: compiled from: TextItem.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$Companion;", "", "<init>", "()V", "MAX_TITLE_LENGTH", "", "MAX_DESC_LENGTH", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TextItem> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: TextItem.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002\u001a-B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010\u001b\u0012\u0004\b$\u0010!\u001a\u0004\b\u001a\u0010\u001d\"\u0004\b#\u0010\u001fR*\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010%\u0012\u0004\b*\u0010!\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010%\u0012\u0004\b,\u0010!\u001a\u0004\b\"\u0010'\"\u0004\b+\u0010)¨\u0006."}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;", "", "", "title", "desc", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "titleAttr", "descAttr", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getTitle$annotations", "()V", "b", "setDesc", "getDesc$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "d", "()Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "setTitleAttr", "(Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;)V", "getTitleAttr$annotations", "setDescAttr", "getDescAttr$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class TitleDesc {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int e = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String desc;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public TextAttribute titleAttr;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public TextAttribute descAttr;

        /* JADX INFO: compiled from: TextItem.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<TitleDesc> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: TextItem.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/alimtalk/model/component/TextItem.TitleDesc.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem$TitleDesc;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<TitleDesc> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.alimtalk.model.component.TextItem.TitleDesc", aVar, 4);
                j0.p("T", true);
                j0.p("D", true);
                j0.p("TAT", true);
                j0.p("TAD", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TitleDesc deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                TextAttribute textAttribute;
                TextAttribute textAttribute2;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                String str3 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    String str4 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    String str5 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    TextAttribute.a aVar = TextAttribute.a.a;
                    TextAttribute textAttribute3 = (TextAttribute) cVarB.y(serialDescriptor, 2, aVar, (Object) null);
                    str2 = str5;
                    textAttribute2 = (TextAttribute) cVarB.y(serialDescriptor, 3, aVar, (Object) null);
                    textAttribute = textAttribute3;
                    i = 15;
                    str = str4;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    String str6 = null;
                    TextAttribute textAttribute4 = null;
                    TextAttribute textAttribute5 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i2 |= 1;
                        } else if (iU == 1) {
                            str6 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str6);
                            i2 |= 2;
                        } else if (iU == 2) {
                            textAttribute4 = (TextAttribute) cVarB.y(serialDescriptor, 2, TextAttribute.a.a, textAttribute4);
                            i2 |= 4;
                        } else {
                            if (iU != 3) {
                                throw new UnknownFieldException(iU);
                            }
                            textAttribute5 = (TextAttribute) cVarB.y(serialDescriptor, 3, TextAttribute.a.a, textAttribute5);
                            i2 |= 8;
                        }
                    }
                    i = i2;
                    str = str3;
                    str2 = str6;
                    textAttribute = textAttribute4;
                    textAttribute2 = textAttribute5;
                }
                cVarB.c(serialDescriptor);
                return new TitleDesc(i, str, str2, textAttribute, textAttribute2, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, TitleDesc value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                TitleDesc.f(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                KSerializer<?> kSerializerU = Ny0.a.u(y0);
                KSerializer<?> kSerializerU2 = Ny0.a.u(y0);
                TextAttribute.a aVar = TextAttribute.a.a;
                return new KSerializer[]{kSerializerU, kSerializerU2, Ny0.a.u(aVar), Ny0.a.u(aVar)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public TitleDesc() {
            this((String) null, (String) null, (TextAttribute) null, (TextAttribute) null, 15, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void f(TitleDesc self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.title != null) {
                output.z(serialDesc, 0, Y0.a, self.title);
            }
            if (output.o(serialDesc, 1) || self.desc != null) {
                output.z(serialDesc, 1, Y0.a, self.desc);
            }
            if (output.o(serialDesc, 2) || self.titleAttr != null) {
                output.z(serialDesc, 2, TextAttribute.a.a, self.titleAttr);
            }
            if (!output.o(serialDesc, 3) && self.descAttr == null) {
                return;
            }
            output.z(serialDesc, 3, TextAttribute.a.a, self.descAttr);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextAttribute getDescAttr() {
            return this.descAttr;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextAttribute getTitleAttr() {
            return this.titleAttr;
        }

        public final boolean e() {
            String str = this.title;
            return !(str == null || StringsKt__StringsKt.z0(str));
        }

        public /* synthetic */ TitleDesc(int i, String str, String str2, TextAttribute textAttribute, TextAttribute textAttribute2, T0 t0) {
            if ((i & 1) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 2) == 0) {
                this.desc = null;
            } else {
                this.desc = str2;
            }
            if ((i & 4) == 0) {
                this.titleAttr = null;
            } else {
                this.titleAttr = textAttribute;
            }
            if ((i & 8) == 0) {
                this.descAttr = null;
            } else {
                this.descAttr = textAttribute2;
            }
        }

        public TitleDesc(String str, String str2, TextAttribute textAttribute, TextAttribute textAttribute2) {
            this.title = str;
            this.desc = str2;
            this.titleAttr = textAttribute;
            this.descAttr = textAttribute2;
        }

        public /* synthetic */ TitleDesc(String str, String str2, TextAttribute textAttribute, TextAttribute textAttribute2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : textAttribute, (i & 8) != 0 ? null : textAttribute2);
        }
    }

    /* JADX INFO: compiled from: TextItem.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/alimtalk/model/component/TextItem.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/alimtalk/model/component/TextItem;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<TextItem> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.alimtalk.model.component.TextItem", aVar, 1);
            j0.p("TD", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextItem deserialize(Decoder decoder) throws UnknownFieldException {
            TitleDesc titleDesc;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i = 1;
            T0 t0 = null;
            if (cVarB.i()) {
                titleDesc = (TitleDesc) cVarB.y(serialDescriptor, 0, TitleDesc.a.a, (Object) null);
            } else {
                boolean z = true;
                int i2 = 0;
                titleDesc = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else {
                        if (iU != 0) {
                            throw new UnknownFieldException(iU);
                        }
                        titleDesc = (TitleDesc) cVarB.y(serialDescriptor, 0, TitleDesc.a.a, titleDesc);
                        i2 = 1;
                    }
                }
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new TextItem(i, titleDesc, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, TextItem value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            TextItem.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{Ny0.a.u(TitleDesc.a.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextItem() {
        TitleDesc titleDesc = null;
        this(titleDesc, 1, (DefaultConstructorMarker) titleDesc);
    }

    @JvmStatic
    public static final /* synthetic */ void g(TextItem self, d output, SerialDescriptor serialDesc) {
        if (!output.o(serialDesc, 0) && self.titleDesc == null) {
            return;
        }
        output.z(serialDesc, 0, TitleDesc.a.a, self.titleDesc);
    }

    public final String a() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.getDesc();
        }
        return null;
    }

    public final String b() {
        String desc;
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc == null || (desc = titleDesc.getDesc()) == null) {
            return "";
        }
        int length = desc.length();
        int i = d;
        if (length > i) {
            desc = desc.substring(0, i);
            Intrinsics.i(desc, "substring(...)");
        }
        return desc == null ? "" : desc;
    }

    public final String c() {
        String title;
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc == null || (title = titleDesc.getTitle()) == null) {
            return "";
        }
        int length = title.length();
        int i = c;
        if (length <= i) {
            return title;
        }
        String strSubstring = title.substring(0, i);
        Intrinsics.i(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String d() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.getTitle();
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final TitleDesc getTitleDesc() {
        return this.titleDesc;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TextItem) && Intrinsics.e(this.titleDesc, ((TextItem) other).titleDesc);
    }

    public final boolean f() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc != null) {
            return titleDesc.e();
        }
        return false;
    }

    public int hashCode() {
        TitleDesc titleDesc = this.titleDesc;
        if (titleDesc == null) {
            return 0;
        }
        return titleDesc.hashCode();
    }

    public String toString() {
        return "TextItem(titleDesc=" + this.titleDesc + ")";
    }

    public /* synthetic */ TextItem(int i, TitleDesc titleDesc, T0 t0) {
        if ((i & 1) == 0) {
            this.titleDesc = null;
        } else {
            this.titleDesc = titleDesc;
        }
    }

    public TextItem(TitleDesc titleDesc) {
        this.titleDesc = titleDesc;
    }

    public /* synthetic */ TextItem(TitleDesc titleDesc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : titleDesc);
    }
}
