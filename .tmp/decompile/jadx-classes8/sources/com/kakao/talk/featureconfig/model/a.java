package com.kakao.talk.featureconfig.model;

import Ry0.D;
import Ry0.b;
import Ry0.c;
import Ry0.i;
import Ry0.k;
import em.t;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ExpiringMediaConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/featureconfig/model/a;", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "<init>", "()V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "d", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/featureconfig/model/ExpiringMediaConfig;)V", "", "c", "()Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a implements KSerializer<ExpiringMediaConfig> {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SerialDescriptor descriptor = ExpiringMediaConfig.INSTANCE.serializer().getDescriptor();
    public static final int c = 8;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.SerializationException */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExpiringMediaConfig deserialize(Decoder decoder) throws SerializationException {
        JsonObject jsonObjectO;
        JsonElement jsonElement;
        JsonObject jsonObjectO2;
        JsonElement jsonElement2;
        JsonElement jsonElementB;
        JsonObject jsonObjectO3;
        Intrinsics.j(decoder, "decoder");
        if (!(decoder instanceof i)) {
            throw new IllegalArgumentException("MediaExpirationSerializer can only be used with Json");
        }
        i iVar = (i) decoder;
        JsonObject jsonObjectO4 = k.o(iVar.q());
        b json = iVar.getJson();
        String strC = c();
        D d = new D();
        JsonElement jsonElement3 = (JsonElement) jsonObjectO4.get("alert_config");
        if (jsonElement3 == null || (jsonObjectO = k.o(jsonElement3)) == null || (jsonElement = (JsonElement) jsonObjectO.get(strC)) == null) {
            throw new SerializationException("Missing alert_config." + strC);
        }
        d.b("alert_config", jsonElement);
        JsonElement jsonElement4 = (JsonElement) jsonObjectO4.get("target_user");
        if (jsonElement4 == null || (jsonObjectO2 = k.o(jsonElement4)) == null || (jsonElement2 = (JsonElement) jsonObjectO2.get(strC)) == null) {
            throw new SerializationException("Missing target_user." + strC);
        }
        d.b("target_user", jsonElement2);
        JsonElement jsonElement5 = (JsonElement) jsonObjectO4.get("alert_off_version");
        if (jsonElement5 == null || (jsonObjectO3 = k.o(jsonElement5)) == null || (jsonElementB = (JsonElement) jsonObjectO3.get(strC)) == null) {
            jsonElementB = new c().b();
        }
        d.b("alert_off_version", jsonElementB);
        Set setEntrySet = jsonObjectO4.entrySet();
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (!CollectionsKt.listOf(new String[]{"alert_config", "target_user", "alert_off_version"}).contains(((Map.Entry) obj).getKey())) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry : arrayList) {
            d.b((String) entry.getKey(), (JsonElement) entry.getValue());
        }
        return (ExpiringMediaConfig) json.d(ExpiringMediaConfig.INSTANCE.serializer(), d.a());
    }

    public final String c() {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(Boolean.valueOf(t.a().i().getDrawerUserInfo().b()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.e(objB) != null) {
            objB = Boolean.FALSE;
        }
        return ((Boolean) objB).booleanValue() ? "paid" : "free";
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void serialize(Encoder encoder, ExpiringMediaConfig value) {
        Intrinsics.j(encoder, "encoder");
        Intrinsics.j(value, "value");
        ExpiringMediaConfig.INSTANCE.serializer().serialize(encoder, value);
    }

    public SerialDescriptor getDescriptor() {
        return descriptor;
    }
}
