package Io;

import android.text.Spanned;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.widget.chip.type.SpoilerBackgroundSpan;
import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Io.b, reason: from toString */
/* JADX INFO: compiled from: SpoilerAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0016B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"LIo/b;", "", "", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "<init>", "(Ljava/util/List;)V", "", "mentionName", "spoilerName", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "setSpoilers", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpoilerAttachment {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public List<Spoiler> spoilers;

    /* JADX INFO: renamed from: Io.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SpoilerAttachment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LIo/b$a;", "", "<init>", "()V", "Landroid/text/Spanned;", "message", "LIo/b;", "a", "(Landroid/text/Spanned;)LIo/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SpoilerAttachment a(Spanned message) {
            Intrinsics.j(message, "message");
            ArrayList arrayList = new ArrayList();
            SpoilerBackgroundSpan[] spoilerBackgroundSpanArr = (SpoilerBackgroundSpan[]) message.getSpans(0, message.length(), SpoilerBackgroundSpan.class);
            Intrinsics.g(spoilerBackgroundSpanArr);
            if (!(spoilerBackgroundSpanArr.length == 0)) {
                for (SpoilerBackgroundSpan spoilerBackgroundSpan : spoilerBackgroundSpanArr) {
                    int spanStart = message.getSpanStart(spoilerBackgroundSpan);
                    arrayList.add(new Spoiler(spanStart, message.getSpanEnd(spoilerBackgroundSpan) - spanStart));
                }
            }
            return new SpoilerAttachment(arrayList);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpoilerAttachment() {
        List list = null;
        this(list, 1, list);
    }

    public static final Spoiler d(String str, String str2, Spoiler spoiler) {
        Intrinsics.j(spoiler, "spoiler");
        return spoiler.getLoc() == 0 ? Spoiler.b(spoiler, 0, spoiler.getLength() + (str.length() - str2.length()), 1, null) : Spoiler.b(spoiler, spoiler.getLoc() + (str.length() - str2.length()), 0, 2, null);
    }

    public final List<Spoiler> b() {
        return this.spoilers;
    }

    public final void c(final String mentionName, final String spoilerName) {
        Intrinsics.j(mentionName, "mentionName");
        Intrinsics.j(spoilerName, "spoilerName");
        List<Spoiler> mutableList = CollectionsKt.toMutableList(this.spoilers);
        mutableList.replaceAll(new UnaryOperator() { // from class: Io.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SpoilerAttachment.d(mentionName, spoilerName, (Spoiler) obj);
            }
        });
        this.spoilers = mutableList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SpoilerAttachment) && Intrinsics.e(this.spoilers, ((SpoilerAttachment) other).spoilers);
    }

    public int hashCode() {
        return this.spoilers.hashCode();
    }

    public String toString() {
        return "SpoilerAttachment(spoilers=" + this.spoilers + ")";
    }

    public SpoilerAttachment(List<Spoiler> list) {
        Intrinsics.j(list, "spoilers");
        this.spoilers = list;
    }

    public /* synthetic */ SpoilerAttachment(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
