package kq;

import java.util.Map;
import jq.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kq.b, reason: from toString */
/* JADX INFO: compiled from: LocoHook.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\"R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0018\u0010%R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b \u0010(¨\u0006)"}, d2 = {"Lkq/b;", "", "", "hookId", "", "clientName", "host", "port", "Ljq/d;", "method", "", "fields", "", "status", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjq/d;Ljava/util/Map;S)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljava/lang/String;", "getClientName", "c", "d", "getPort", "e", "Ljq/d;", "()Ljq/d;", "f", "Ljava/util/Map;", "()Ljava/util/Map;", "g", "S", "()S", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Response {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int hookId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String clientName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String host;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int port;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final d method;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Map<String, Object> fields;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final short status;

    public Response(int i, String str, String str2, int i2, d dVar, Map<String, ? extends Object> map, short s) {
        Intrinsics.j(str, "clientName");
        Intrinsics.j(str2, "host");
        Intrinsics.j(dVar, "method");
        Intrinsics.j(map, "fields");
        this.hookId = i;
        this.clientName = str;
        this.host = str2;
        this.port = i2;
        this.method = dVar;
        this.fields = map;
        this.status = s;
    }

    public Map<String, Object> a() {
        return this.fields;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public int getHookId() {
        return this.hookId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public d getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final short getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return this.hookId == response.hookId && Intrinsics.e(this.clientName, response.clientName) && Intrinsics.e(this.host, response.host) && this.port == response.port && this.method == response.method && Intrinsics.e(this.fields, response.fields) && this.status == response.status;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.hookId) * 31) + this.clientName.hashCode()) * 31) + this.host.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.method.hashCode()) * 31) + this.fields.hashCode()) * 31) + Short.hashCode(this.status);
    }

    public String toString() {
        return "Response(hookId=" + this.hookId + ", clientName=" + this.clientName + ", host=" + this.host + ", port=" + this.port + ", method=" + this.method + ", fields=" + this.fields + ", status=" + ((int) this.status) + ")";
    }
}
