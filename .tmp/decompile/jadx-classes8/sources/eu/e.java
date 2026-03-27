package eu;

import Yt.ExpiringMediaAlarmLog;
import Yt.ExpiringMediaFileItem;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExpiringMediaAlarmItemUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LYt/d;", "Leu/d;", "d", "(LYt/d;)Leu/d;", "Leu/c;", "c", "(LYt/d;)Leu/c;", "Leu/b;", "b", "(LYt/d;)Leu/b;", "", "Leu/a;", "a", "(LYt/d;)Ljava/util/List;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {
    public static final List<Preview> a(ExpiringMediaAlarmLog expiringMediaAlarmLog) {
        List<Yt.f> listH = expiringMediaAlarmLog.h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof Yt.i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new Preview((Yt.i) it.next()));
        }
        return arrayList2;
    }

    public static final Summary b(ExpiringMediaAlarmLog expiringMediaAlarmLog) {
        int size = expiringMediaAlarmLog.h().size();
        List<Yt.f> listH = expiringMediaAlarmLog.h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof Yt.i) {
                arrayList.add(obj);
            }
        }
        List<Yt.f> listH2 = expiringMediaAlarmLog.h();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listH2) {
            if (obj2 instanceof ExpiringMediaFileItem) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList.size();
        int size3 = arrayList2.size();
        Iterator it = arrayList.iterator();
        long size4 = 0;
        long size5 = 0;
        while (it.hasNext()) {
            size4 += ((Yt.i) it.next()).getSize();
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            size5 += ((ExpiringMediaFileItem) it2.next()).getSize();
        }
        return new Summary(size, size2, size3, size4, size5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.time.LocalDateTime] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Text c(ExpiringMediaAlarmLog expiringMediaAlarmLog) {
        fu.j jVar = fu.j.a;
        ?? localDateTime = Instant.ofEpochMilli(expiringMediaAlarmLog.getCreatedAt()).atZone(ZoneId.systemDefault()).toLocalDateTime();
        Intrinsics.i((Object) localDateTime, "toLocalDateTime(...)");
        return new Text(jVar.e(localDateTime, expiringMediaAlarmLog.getControlPolicy_d(), expiringMediaAlarmLog.getControlPolicy_e()));
    }

    public static final ExpiringMediaAlarmItemUiState d(ExpiringMediaAlarmLog expiringMediaAlarmLog) {
        Intrinsics.j(expiringMediaAlarmLog, "<this>");
        return new ExpiringMediaAlarmItemUiState(expiringMediaAlarmLog.getId(), expiringMediaAlarmLog.getCreatedAt(), expiringMediaAlarmLog.h(), c(expiringMediaAlarmLog), b(expiringMediaAlarmLog), a(expiringMediaAlarmLog));
    }
}
