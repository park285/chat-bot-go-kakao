package com.kakao.talk.bubble.plusleverage.model.component;

import My0.o;
import My0.p;
import Py0.c;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Ry0.C2534m;
import an.C1582d;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusDate;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusOption;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import en.d;
import in.w;
import iq.EnumC2825b;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusQuiz.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b2\b\u0007\u0018\u0000 [2\u00020\u0001:\u0002-[B\u0089\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015BË\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0014\u0010!J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u00102\u001a\u0004\b/\u00100R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u00102\u001a\u0004\b5\u00106R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u00102\u001a\u0004\b:\u0010;R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\bA\u00102\u001a\u0004\b?\u0010@R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u00109\u0012\u0004\bC\u00102\u001a\u0004\bB\u0010;R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010E\u0012\u0004\bG\u00102\u001a\u0004\b=\u0010FR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010H\u0012\u0004\bK\u00102\u001a\u0004\bI\u0010JR(\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bI\u00109\u0012\u0004\bM\u00102\u001a\u0004\bL\u0010;R(\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00109\u0012\u0004\bO\u00102\u001a\u0004\bN\u0010;R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00109R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u00109R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00109R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u00109R(\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068FX\u0087\u0004¢\u0006\u0012\n\u0004\bS\u00109\u0012\u0004\bT\u00102\u001a\u0004\bP\u0010;R(\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068FX\u0087\u0004¢\u0006\u0012\n\u0004\bU\u00109\u0012\u0004\bV\u00102\u001a\u0004\bD\u0010;R(\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068FX\u0087\u0004¢\u0006\u0012\n\u0004\bW\u00109\u0012\u0004\bX\u00102\u001a\u0004\b8\u0010;R(\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00068FX\u0087\u0004¢\u0006\u0012\n\u0004\bY\u00109\u0012\u0004\bZ\u00102\u001a\u0004\b3\u0010;¨\u0006\\"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "Len/d;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "quizHeader", "", "thumbnailCount", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;", "thumbnailListParam", "", "optionLayout", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusOption;", "optionListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusDate;", "date", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListParam", "afterButtonListParam", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;ILjava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusDate;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;Ljava/util/List;Ljava/util/List;)V", "seen0", "validThumbnailList", "validOptionList", "validButtonList", "validAfterButtonList", "thumbnailList", "optionList", "buttonList", "afterButtonList", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;ILjava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusDate;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "isValid", "()Z", "a", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "g", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "getQuizHeader$annotations", "()V", "b", "I", "i", "()I", "getThumbnailCount$annotations", "c", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "d", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "getOptionLayout$annotations", "getOptionListParam", "getOptionListParam$annotations", "f", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusDate;", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusDate;", "getDate$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "h", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "getTextItem$annotations", "getButtonListParam", "getButtonListParam$annotations", "getAfterButtonListParam", "getAfterButtonListParam$annotations", "j", "l", "m", "n", "getThumbnailList$annotations", "o", "getOptionList$annotations", "p", "getButtonList$annotations", "q", "getAfterButtonList$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PlusQuiz implements d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int r = 8;

    @JvmField
    public static final KSerializer<Object>[] s;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PlusHeader quizHeader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int thumbnailCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<PlusThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String optionLayout;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<PlusOption> optionListParam;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PlusDate date;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final PlusTextItem textItem;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<PlusButtonListItem> afterButtonListParam;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<PlusOption> validOptionList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public List<PlusButtonListItem> validAfterButtonList;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final List<PlusThumbnailListItem> thumbnailList;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List<PlusOption> optionList;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final List<PlusButtonListItem> afterButtonList;

    /* JADX INFO: compiled from: PlusQuiz.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusQuiz> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusQuiz.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/component/PlusQuiz.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusQuiz> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.plusleverage.model.component.PlusQuiz", aVar, 13);
            j0.p("QHD", true);
            j0.p("THC", true);
            j0.p("OPTIONLAYOUT", true);
            j0.p("DATE", true);
            j0.p("TI", true);
            j0.p("validThumbnailList", true);
            j0.p("validOptionList", true);
            j0.p("validButtonList", true);
            j0.p("validAfterButtonList", true);
            j0.p("THL", true);
            j0.p("OPTIONLIST", true);
            j0.p("BUL", true);
            j0.p("AFTERBUL", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusQuiz deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            List list;
            List list2;
            PlusTextItem plusTextItem;
            PlusHeader plusHeader;
            List list3;
            List list4;
            List list5;
            List list6;
            List list7;
            List list8;
            PlusDate plusDate;
            String str;
            int i2;
            int i3;
            int i4;
            int i5;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PlusQuiz.s;
            if (cVarB.i()) {
                PlusHeader plusHeader2 = (PlusHeader) cVarB.y(serialDescriptor, 0, PlusHeader.a.a, (Object) null);
                int iE = cVarB.e(serialDescriptor, 1);
                String str2 = (String) cVarB.y(serialDescriptor, 2, Y0.a, (Object) null);
                PlusDate plusDate2 = (PlusDate) cVarB.y(serialDescriptor, 3, PlusDate.a.a, (Object) null);
                PlusTextItem plusTextItem2 = (PlusTextItem) cVarB.y(serialDescriptor, 4, PlusTextItem.a.a, (Object) null);
                List list9 = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], (Object) null);
                List list10 = (List) cVarB.y(serialDescriptor, 6, cVarArr[6], (Object) null);
                List list11 = (List) cVarB.y(serialDescriptor, 7, cVarArr[7], (Object) null);
                List list12 = (List) cVarB.y(serialDescriptor, 8, cVarArr[8], (Object) null);
                List list13 = (List) cVarB.y(serialDescriptor, 9, cVarArr[9], (Object) null);
                List list14 = (List) cVarB.y(serialDescriptor, 10, cVarArr[10], (Object) null);
                i = 8191;
                i2 = iE;
                list4 = (List) cVarB.y(serialDescriptor, 11, cVarArr[11], (Object) null);
                plusHeader = plusHeader2;
                plusDate = plusDate2;
                plusTextItem = plusTextItem2;
                str = str2;
                list3 = (List) cVarB.y(serialDescriptor, 12, cVarArr[12], (Object) null);
                list8 = list14;
                list5 = list13;
                list7 = list11;
                list2 = list10;
                list = list9;
                list6 = list12;
            } else {
                int i6 = 12;
                int iE2 = 0;
                List list15 = null;
                List list16 = null;
                PlusTextItem plusTextItem3 = null;
                PlusHeader plusHeader3 = null;
                int i7 = 10;
                int i8 = 9;
                int i9 = 7;
                int i10 = 6;
                int i11 = 5;
                int i12 = 8;
                boolean z = true;
                i = 0;
                String str3 = null;
                List list17 = null;
                List list18 = null;
                List list19 = null;
                List list20 = null;
                List list21 = null;
                List list22 = null;
                PlusDate plusDate3 = null;
                while (z) {
                    int i13 = i6;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            str3 = str3;
                            i11 = 5;
                            i10 = 6;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            plusHeader3 = plusHeader3;
                            i6 = 12;
                            break;
                        case 0:
                            i3 = iE2;
                            i |= 1;
                            str3 = str3;
                            i6 = 12;
                            i11 = 5;
                            i10 = 6;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            plusHeader3 = (PlusHeader) cVarB.y(serialDescriptor, 0, PlusHeader.a.a, plusHeader3);
                            iE2 = i3;
                            break;
                        case 1:
                            i |= 2;
                            iE2 = cVarB.e(serialDescriptor, 1);
                            i6 = 12;
                            i11 = 5;
                            i10 = 6;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 2:
                            i4 = iE2;
                            str3 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str3);
                            i |= 4;
                            iE2 = i4;
                            i6 = 12;
                            i11 = 5;
                            i10 = 6;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 3:
                            i4 = iE2;
                            plusDate3 = (PlusDate) cVarB.y(serialDescriptor, 3, PlusDate.a.a, plusDate3);
                            i |= 8;
                            iE2 = i4;
                            i6 = 12;
                            i11 = 5;
                            i10 = 6;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 4:
                            i4 = iE2;
                            plusTextItem3 = (PlusTextItem) cVarB.y(serialDescriptor, 4, PlusTextItem.a.a, plusTextItem3);
                            i |= 16;
                            iE2 = i4;
                            i6 = 12;
                            i11 = 5;
                            i10 = 6;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 5:
                            list15 = (List) cVarB.y(serialDescriptor, i11, cVarArr[i11], list15);
                            i |= 32;
                            iE2 = iE2;
                            i6 = 12;
                            i10 = 6;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 6:
                            list16 = (List) cVarB.y(serialDescriptor, i10, cVarArr[i10], list16);
                            i |= 64;
                            iE2 = iE2;
                            i6 = 12;
                            i9 = 7;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 7:
                            list21 = (List) cVarB.y(serialDescriptor, i9, cVarArr[i9], list21);
                            i |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            iE2 = iE2;
                            i6 = 12;
                            i12 = 8;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 8:
                            list20 = (List) cVarB.y(serialDescriptor, i12, cVarArr[i12], list20);
                            i |= 256;
                            iE2 = iE2;
                            i6 = 12;
                            i8 = 9;
                            i7 = 10;
                            break;
                        case 9:
                            list19 = (List) cVarB.y(serialDescriptor, i8, cVarArr[i8], list19);
                            i |= 512;
                            iE2 = iE2;
                            i6 = 12;
                            i7 = 10;
                            break;
                        case 10:
                            i5 = iE2;
                            list22 = (List) cVarB.y(serialDescriptor, i7, cVarArr[i7], list22);
                            i |= 1024;
                            iE2 = i5;
                            i6 = 12;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            i5 = iE2;
                            list18 = (List) cVarB.y(serialDescriptor, 11, cVarArr[11], list18);
                            i |= 2048;
                            iE2 = i5;
                            i6 = 12;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            i3 = iE2;
                            list17 = (List) cVarB.y(serialDescriptor, i13, cVarArr[i13], list17);
                            i |= 4096;
                            i6 = i13;
                            iE2 = i3;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                list = list15;
                list2 = list16;
                plusTextItem = plusTextItem3;
                plusHeader = plusHeader3;
                list3 = list17;
                list4 = list18;
                list5 = list19;
                list6 = list20;
                list7 = list21;
                list8 = list22;
                plusDate = plusDate3;
                str = str3;
                i2 = iE2;
            }
            int i14 = i;
            cVarB.c(serialDescriptor);
            return new PlusQuiz(i14, plusHeader, i2, str, plusDate, plusTextItem, list, list2, list7, list6, list5, list8, list4, list3, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusQuiz value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.d dVarB = encoder.b(serialDescriptor);
            PlusQuiz.k(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = PlusQuiz.s;
            return new KSerializer[]{Ny0.a.u(PlusHeader.a.a), X.a, Ny0.a.u(Y0.a), Ny0.a.u(PlusDate.a.a), Ny0.a.u(PlusTextItem.a.a), Ny0.a.u(kSerializerArr[5]), Ny0.a.u(kSerializerArr[6]), Ny0.a.u(kSerializerArr[7]), Ny0.a.u(kSerializerArr[8]), Ny0.a.u(kSerializerArr[9]), Ny0.a.u(kSerializerArr[10]), Ny0.a.u(kSerializerArr[11]), Ny0.a.u(kSerializerArr[12])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        PlusThumbnailListItem.a aVar = PlusThumbnailListItem.a.a;
        KSerializer<Object> fVar = new f<>(aVar);
        PlusOption.a aVar2 = PlusOption.a.a;
        KSerializer<Object> fVar2 = new f<>(aVar2);
        PlusButtonListItem.a aVar3 = PlusButtonListItem.a.a;
        s = new KSerializer[]{null, null, null, null, null, fVar, fVar2, new f<>(aVar3), new f<>(aVar3), new f<>(aVar), new f<>(aVar2), new f<>(aVar3), new f<>(aVar3)};
    }

    public PlusQuiz() {
        this(null, 0, null, null, null, null, null, null, null, 511, null);
    }

    @JvmStatic
    public static final /* synthetic */ void k(PlusQuiz self, Py0.d output, SerialDescriptor serialDesc) {
        p[] pVarArr = s;
        if (output.o(serialDesc, 0) || self.quizHeader != null) {
            output.z(serialDesc, 0, PlusHeader.a.a, self.quizHeader);
        }
        if (output.o(serialDesc, 1) || self.thumbnailCount != 0) {
            output.l(serialDesc, 1, self.thumbnailCount);
        }
        if (output.o(serialDesc, 2) || self.optionLayout != null) {
            output.z(serialDesc, 2, Y0.a, self.optionLayout);
        }
        if (output.o(serialDesc, 3) || self.date != null) {
            output.z(serialDesc, 3, PlusDate.a.a, self.date);
        }
        if (output.o(serialDesc, 4) || self.textItem != null) {
            output.z(serialDesc, 4, PlusTextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 5) || self.validThumbnailList != null) {
            output.z(serialDesc, 5, pVarArr[5], self.validThumbnailList);
        }
        if (output.o(serialDesc, 6) || self.validOptionList != null) {
            output.z(serialDesc, 6, pVarArr[6], self.validOptionList);
        }
        if (output.o(serialDesc, 7) || self.validButtonList != null) {
            output.z(serialDesc, 7, pVarArr[7], self.validButtonList);
        }
        if (output.o(serialDesc, 8) || self.validAfterButtonList != null) {
            output.z(serialDesc, 8, pVarArr[8], self.validAfterButtonList);
        }
        if (output.o(serialDesc, 9) || !Intrinsics.e(self.j(), self.thumbnailListParam)) {
            output.z(serialDesc, 9, pVarArr[9], self.j());
        }
        if (output.o(serialDesc, 10) || !Intrinsics.e(self.f(), self.optionListParam)) {
            output.z(serialDesc, 10, pVarArr[10], self.f());
        }
        if (output.o(serialDesc, 11) || !Intrinsics.e(self.c(), self.buttonListParam)) {
            output.z(serialDesc, 11, pVarArr[11], self.c());
        }
        if (!output.o(serialDesc, 12) && Intrinsics.e(self.b(), self.afterButtonListParam)) {
            return;
        }
        output.z(serialDesc, 12, pVarArr[12], self.b());
    }

    public final List<PlusButtonListItem> b() {
        List<PlusButtonListItem> list;
        if (this.validAfterButtonList == null) {
            List<PlusButtonListItem> listP = C2534m.p(this.afterButtonList);
            if (listP != null) {
                List<PlusButtonListItem> list2 = listP;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    ((PlusButtonListItem) it.next()).f(C1582d.a.AfterButtonListItem);
                }
                list = list2;
            } else {
                list = null;
            }
            this.validAfterButtonList = list;
        }
        return this.validAfterButtonList;
    }

    public final List<PlusButtonListItem> c() {
        List<PlusButtonListItem> list;
        if (this.validButtonList == null) {
            List<PlusButtonListItem> listP = C2534m.p(this.buttonList);
            if (listP != null) {
                List<PlusButtonListItem> list2 = listP;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    ((PlusButtonListItem) it.next()).f(C1582d.a.ButtonListItem);
                }
                list = list2;
            } else {
                list = null;
            }
            this.validButtonList = list;
        }
        return this.validButtonList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PlusDate getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOptionLayout() {
        return this.optionLayout;
    }

    public final List<PlusOption> f() {
        if (this.validOptionList == null) {
            this.validOptionList = C2534m.o(this.optionList);
        }
        return this.validOptionList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PlusHeader getQuizHeader() {
        return this.quizHeader;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PlusTextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getThumbnailCount() {
        return this.thumbnailCount;
    }

    @Override // en.d
    public boolean isValid() {
        PlusDate plusDate;
        c();
        b();
        PlusHeader plusHeader = this.quizHeader;
        if (plusHeader == null || !plusHeader.isValid() || (plusDate = this.date) == null || !plusDate.isValid() || !w.a.INSTANCE.b(this.optionLayout) || f() == null) {
            return false;
        }
        List<PlusOption> listF = f();
        Intrinsics.g(listF);
        int size = listF.size();
        return 2 <= size && size < 7;
    }

    public final List<PlusThumbnailListItem> j() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C2534m.p(this.thumbnailList);
        }
        return this.validThumbnailList;
    }

    public /* synthetic */ PlusQuiz(int i, PlusHeader plusHeader, int i2, String str, PlusDate plusDate, PlusTextItem plusTextItem, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, T0 t0) {
        if ((i & 1) == 0) {
            this.quizHeader = null;
        } else {
            this.quizHeader = plusHeader;
        }
        if ((i & 2) == 0) {
            this.thumbnailCount = 0;
        } else {
            this.thumbnailCount = i2;
        }
        this.thumbnailListParam = null;
        if ((i & 4) == 0) {
            this.optionLayout = null;
        } else {
            this.optionLayout = str;
        }
        this.optionListParam = null;
        if ((i & 8) == 0) {
            this.date = null;
        } else {
            this.date = plusDate;
        }
        if ((i & 16) == 0) {
            this.textItem = null;
        } else {
            this.textItem = plusTextItem;
        }
        this.buttonListParam = null;
        this.afterButtonListParam = null;
        if ((i & 32) == 0) {
            this.validThumbnailList = null;
        } else {
            this.validThumbnailList = list;
        }
        if ((i & 64) == 0) {
            this.validOptionList = null;
        } else {
            this.validOptionList = list2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list3;
        }
        if ((i & 256) == 0) {
            this.validAfterButtonList = null;
        } else {
            this.validAfterButtonList = list4;
        }
        if ((i & 512) == 0) {
            this.thumbnailList = null;
        } else {
            this.thumbnailList = list5;
        }
        if ((i & 1024) == 0) {
            this.optionList = null;
        } else {
            this.optionList = list6;
        }
        if ((i & 2048) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list7;
        }
        if ((i & 4096) == 0) {
            this.afterButtonList = null;
        } else {
            this.afterButtonList = list8;
        }
    }

    public PlusQuiz(PlusHeader plusHeader, int i, List<PlusThumbnailListItem> list, String str, List<PlusOption> list2, PlusDate plusDate, PlusTextItem plusTextItem, List<PlusButtonListItem> list3, List<PlusButtonListItem> list4) {
        this.quizHeader = plusHeader;
        this.thumbnailCount = i;
        this.thumbnailListParam = list;
        this.optionLayout = str;
        this.optionListParam = list2;
        this.date = plusDate;
        this.textItem = plusTextItem;
        this.buttonListParam = list3;
        this.afterButtonListParam = list4;
        this.thumbnailList = list;
        this.optionList = list2;
        this.buttonList = list3;
        this.afterButtonList = list4;
    }

    public /* synthetic */ PlusQuiz(PlusHeader plusHeader, int i, List list, String str, List list2, PlusDate plusDate, PlusTextItem plusTextItem, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : plusHeader, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : list2, (i2 & 32) != 0 ? null : plusDate, (i2 & 64) != 0 ? null : plusTextItem, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : list3, (i2 & 256) != 0 ? null : list4);
    }
}
