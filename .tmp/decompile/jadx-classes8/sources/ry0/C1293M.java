package ry0;

import Ry0.k;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: renamed from: Xp.M, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RevisionInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LXp/M;", "Landroid/util/SparseArray;", "LXp/L;", "Lkotlinx/serialization/json/JsonArray;", "jsonArray", "<init>", "(Lkotlinx/serialization/json/JsonArray;)V", "revisionInfoArray", "c", "(LXp/M;)LXp/M;", "Lkotlinx/serialization/json/JsonElement;", "jsonElement", "", "d", "(Lkotlinx/serialization/json/JsonElement;)Z", "C", "Lkotlinx/serialization/json/JsonArray;", "b", "()Lkotlinx/serialization/json/JsonArray;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1293M extends SparseArray<C1292L> {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final JsonArray jsonArray;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1293M(JsonArray jsonArray) {
        super(jsonArray.size());
        Intrinsics.j(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        for (Object obj : jsonArray) {
            if (d((JsonElement) obj)) {
                arrayList.add(obj);
            }
        }
        this.jsonArray = new JsonArray(arrayList);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final JsonArray getJsonArray() {
        return this.jsonArray;
    }

    public final C1293M c(C1293M revisionInfoArray) {
        Intrinsics.j(revisionInfoArray, "revisionInfoArray");
        JsonArray jsonArray = revisionInfoArray.jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(jsonArray, 10));
        Iterator it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(k.o((JsonElement) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(C1292L.a(C1292L.b((JsonObject) it2.next())));
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            JsonObject jsonObject = ((C1292L) it3.next()).getJsonObject();
            put(C1292L.d(jsonObject), C1292L.a(jsonObject));
        }
        return this;
    }

    public final boolean d(JsonElement jsonElement) {
        try {
            return C1292L.d(C1292L.b(k.o(jsonElement))) == 0;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }
}
