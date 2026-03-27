package com.kakao.talk.chat.emoji;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.chat.emoji.EmojiInfo;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: compiled from: EmojiAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tB;\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u001cJ\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u001cR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010'\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010\u001cR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010*\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "Landroid/os/Parcelable;", "", "countsOfEmoji", "sumOfEmojiAltTextLen", "", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "emojiInfoList", "<init>", "(IILjava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIILjava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/chat/emoji/EmojiAttachment;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "I", "b", "getCountsOfEmoji$annotations", "()V", "D", "h", "getSumOfEmojiAltTextLen$annotations", "E", "Ljava/util/List;", "c", "()Ljava/util/List;", "getEmojiInfoList$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmojiAttachment implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final int countsOfEmoji;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final int sumOfEmojiAltTextLen;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final List<EmojiInfo> emojiInfoList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;
    public static final Parcelable.Creator<EmojiAttachment> CREATOR = new b();

    @JvmField
    public static final KSerializer<Object>[] G = {null, null, new f<>(EmojiInfo.a.a)};

    /* JADX INFO: compiled from: EmojiAttachment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chat/emoji/EmojiAttachment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<EmojiAttachment> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: EmojiAttachment.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chat/emoji/EmojiAttachment.$serializer", "LQy0/N;", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chat/emoji/EmojiAttachment;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<EmojiAttachment> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.chat.emoji.EmojiAttachment", aVar, 3);
            j0.p("total_item", true);
            j0.p("total_len", true);
            j0.p("items", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final EmojiAttachment deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            int i;
            int i2;
            List list;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = EmojiAttachment.G;
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                int iE2 = cVarB.e(serialDescriptor, 1);
                list = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], (Object) null);
                i = 7;
                i2 = iE2;
            } else {
                boolean z = true;
                iE = 0;
                int iE3 = 0;
                List list2 = null;
                int i3 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        iE = cVarB.e(serialDescriptor, 0);
                        i3 |= 1;
                    } else if (iU == 1) {
                        iE3 = cVarB.e(serialDescriptor, 1);
                        i3 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        list2 = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], list2);
                        i3 |= 4;
                    }
                }
                i = i3;
                i2 = iE3;
                list = list2;
            }
            int i4 = iE;
            cVarB.c(serialDescriptor);
            return new EmojiAttachment(i, i4, i2, list, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, EmojiAttachment value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            EmojiAttachment.i(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = EmojiAttachment.G[2];
            X x = X.a;
            return new KSerializer[]{x, x, kSerializer};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: EmojiAttachment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<EmojiAttachment> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EmojiAttachment createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(EmojiInfo.CREATOR.createFromParcel(parcel));
            }
            return new EmojiAttachment(i, i2, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final EmojiAttachment[] newArray(int i) {
            return new EmojiAttachment[i];
        }
    }

    public EmojiAttachment() {
        this(0, 0, (List) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void i(EmojiAttachment self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = G;
        if (output.o(serialDesc, 0) || self.countsOfEmoji != 0) {
            output.l(serialDesc, 0, self.countsOfEmoji);
        }
        if (output.o(serialDesc, 1) || self.sumOfEmojiAltTextLen != 0) {
            output.l(serialDesc, 1, self.sumOfEmojiAltTextLen);
        }
        if (!output.o(serialDesc, 2) && Intrinsics.e(self.emojiInfoList, CollectionsKt.emptyList())) {
            return;
        }
        output.B(serialDesc, 2, pVarArr[2], self.emojiInfoList);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCountsOfEmoji() {
        return this.countsOfEmoji;
    }

    public final List<EmojiInfo> c() {
        return this.emojiInfoList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiAttachment)) {
            return false;
        }
        EmojiAttachment emojiAttachment = (EmojiAttachment) other;
        return this.countsOfEmoji == emojiAttachment.countsOfEmoji && this.sumOfEmojiAltTextLen == emojiAttachment.sumOfEmojiAltTextLen && Intrinsics.e(this.emojiInfoList, emojiAttachment.emojiInfoList);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getSumOfEmojiAltTextLen() {
        return this.sumOfEmojiAltTextLen;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.countsOfEmoji) * 31) + Integer.hashCode(this.sumOfEmojiAltTextLen)) * 31) + this.emojiInfoList.hashCode();
    }

    public String toString() {
        return "EmojiAttachment(countsOfEmoji=" + this.countsOfEmoji + ", sumOfEmojiAltTextLen=" + this.sumOfEmojiAltTextLen + ", emojiInfoList=" + this.emojiInfoList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeInt(this.countsOfEmoji);
        dest.writeInt(this.sumOfEmojiAltTextLen);
        List<EmojiInfo> list = this.emojiInfoList;
        dest.writeInt(list.size());
        Iterator<EmojiInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ EmojiAttachment(int i, int i2, int i3, List list, T0 t0) {
        if ((i & 1) == 0) {
            this.countsOfEmoji = 0;
        } else {
            this.countsOfEmoji = i2;
        }
        if ((i & 2) == 0) {
            this.sumOfEmojiAltTextLen = 0;
        } else {
            this.sumOfEmojiAltTextLen = i3;
        }
        if ((i & 4) == 0) {
            this.emojiInfoList = CollectionsKt.emptyList();
        } else {
            this.emojiInfoList = list;
        }
    }

    public EmojiAttachment(int i, int i2, List<EmojiInfo> list) {
        Intrinsics.j(list, "emojiInfoList");
        this.countsOfEmoji = i;
        this.sumOfEmojiAltTextLen = i2;
        this.emojiInfoList = list;
    }

    public /* synthetic */ EmojiAttachment(int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
