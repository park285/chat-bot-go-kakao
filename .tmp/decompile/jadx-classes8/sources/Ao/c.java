package Ao;

import com.kakao.talk.chat.mention.Mention;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ChatMessages.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0016\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012¨\u0006\u001b"}, d2 = {"LAo/c;", "Lkotlin/sequences/Sequence;", "LAo/a;", "", "message", "", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "", "startIndex", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;I)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Ljava/lang/CharSequence;", "b", "I", "LAo/l;", "c", "Ljava/util/List;", "mentionAts", "d", "mentionAtIndex", "e", "atCount", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c implements Sequence<ChatMessageChunk> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CharSequence message;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int startIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<MentionAt> mentionAts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mentionAtIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int atCount;

    /* JADX INFO: compiled from: ChatMessages.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ao/c$a", "", "LAo/a;", "", "hasNext", "()Z", "a", "()LAo/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Iterator<ChatMessageChunk>, KMappedMarker {
        public a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatMessageChunk next() {
            if (c.this.mentionAtIndex > CollectionsKt.getLastIndex(c.this.mentionAts)) {
                ChatMessageChunk chatMessageChunk = new ChatMessageChunk(c.this.message.subSequence(c.this.startIndex, c.this.message.length()), null, 2, null);
                c cVar = c.this;
                cVar.startIndex = cVar.message.length();
                return chatMessageChunk;
            }
            MentionAt mentionAt = (MentionAt) c.this.mentionAts.get(c.this.mentionAtIndex);
            int index = mentionAt.getIndex() - c.this.atCount;
            int i = c.this.startIndex;
            c cVar2 = c.this;
            for (int i2 = 0; i2 < index; i2++) {
                cVar2.atCount++;
                int iV0 = StringsKt__StringsKt.v0(cVar2.message, '@', cVar2.startIndex, false, 4, (Object) null);
                if (iV0 == -1) {
                    ChatMessageChunk chatMessageChunk2 = new ChatMessageChunk(cVar2.message.subSequence(i, cVar2.message.length()), null, 2, null);
                    cVar2.startIndex = cVar2.message.length();
                    return chatMessageChunk2;
                }
                cVar2.startIndex = iV0;
                if (i2 < index - 1) {
                    cVar2.startIndex++;
                }
            }
            if (i < c.this.startIndex) {
                return new ChatMessageChunk(c.this.message.subSequence(i, c.this.startIndex), null, 2, null);
            }
            ChatMessageChunk chatMessageChunk3 = new ChatMessageChunk(c.this.message.subSequence(c.this.startIndex, Math.min(c.this.startIndex + 1 + mentionAt.getLength(), c.this.message.length())), mentionAt);
            c cVar3 = c.this;
            cVar3.mentionAtIndex++;
            cVar3.startIndex += mentionAt.getLength() + 1;
            int i3 = cVar3.atCount;
            CharSequence message = chatMessageChunk3.getMessage();
            int i4 = 0;
            for (int i5 = 0; i5 < message.length(); i5++) {
                if (message.charAt(i5) == '@') {
                    i4++;
                }
            }
            cVar3.atCount = i3 + (i4 - 1);
            return chatMessageChunk3;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return c.this.startIndex < c.this.message.length();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((MentionAt) t).getIndex()), Integer.valueOf(((MentionAt) t2).getIndex()));
        }
    }

    public c(CharSequence charSequence, List<Mention> list, int i) {
        Sequence sequenceAsSequence;
        Sequence sequenceX;
        Sequence sequenceN0;
        List<MentionAt> listS0;
        Intrinsics.j(charSequence, "message");
        this.message = charSequence;
        this.startIndex = i;
        this.mentionAts = (list == null || (sequenceAsSequence = CollectionsKt.asSequence(list)) == null || (sequenceX = SequencesKt___SequencesKt.X(sequenceAsSequence, new Function1() { // from class: Ao.b
            public final Object invoke(Object obj) {
                return c.l((Mention) obj);
            }
        })) == null || (sequenceN0 = SequencesKt___SequencesKt.n0(sequenceX, new b())) == null || (listS0 = SequencesKt___SequencesKt.s0(sequenceN0)) == null) ? CollectionsKt.emptyList() : listS0;
    }

    public static final Sequence l(Mention mention) {
        Intrinsics.j(mention, "mention");
        List<Integer> listB = mention.b();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new MentionAt(mention.getUserId(), ((Number) it.next()).intValue(), mention.getLength()));
        }
        return CollectionsKt.asSequence(arrayList);
    }

    public Iterator<ChatMessageChunk> iterator() {
        return new a();
    }

    public /* synthetic */ c(CharSequence charSequence, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, list, (i2 & 4) != 0 ? 0 : i);
    }
}
