package com.kakao.talk.bubble.plusleverage.model;

import EU.z;
import My0.o;
import Op.c;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import Ry0.k;
import Ry0.r;
import cn.EnumC1821a;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusServiceSetting;
import com.kakao.talk.bubble.plusleverage.model.content.PlusListContent;
import iq.EnumC2825b;
import iy0.s;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PlusLeverageInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0003\b\u0098\u0001\b\u0007\u0018\u0000 Ï\u00012\u00020\u0001:\u0003!Ï\u0001B\u0093\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b(\u0010)B\u0081\u0003\b\u0010\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010,\u001a\u00020*\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010\"\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0002\u0012\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b(\u00102J'\u00109\u001a\u0002082\u0006\u00103\u001a\u00020\u00002\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0001¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0012¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010<J\r\u0010>\u001a\u00020\u0012¢\u0006\u0004\b>\u0010<J\r\u0010?\u001a\u00020\u0012¢\u0006\u0004\b?\u0010<J\r\u0010@\u001a\u00020\u0012¢\u0006\u0004\b@\u0010<J\r\u0010A\u001a\u00020\u0012¢\u0006\u0004\bA\u0010<J\r\u0010B\u001a\u00020\u0012¢\u0006\u0004\bB\u0010<J\r\u0010C\u001a\u00020\u0012¢\u0006\u0004\bC\u0010<J\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u0010<J\r\u0010E\u001a\u00020\u0012¢\u0006\u0004\bE\u0010<J\r\u0010F\u001a\u00020\u0012¢\u0006\u0004\bF\u0010<J\r\u0010G\u001a\u00020\u0012¢\u0006\u0004\bG\u0010<J\r\u0010H\u001a\u00020\u0012¢\u0006\u0004\bH\u0010<J\r\u0010I\u001a\u00020\u0012¢\u0006\u0004\bI\u0010<J\r\u0010J\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010<J\r\u0010K\u001a\u00020\u0012¢\u0006\u0004\bK\u0010<J\r\u0010L\u001a\u00020\u0012¢\u0006\u0004\bL\u0010<J\r\u0010M\u001a\u00020\u0012¢\u0006\u0004\bM\u0010<J\u0015\u0010!\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b!\u0010NJ\u0015\u0010O\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bO\u0010NJ\r\u0010P\u001a\u00020\u0012¢\u0006\u0004\bP\u0010<J\r\u0010Q\u001a\u00020\u0012¢\u0006\u0004\bQ\u0010<J\r\u0010R\u001a\u00020\u0012¢\u0006\u0004\bR\u0010<J\r\u0010S\u001a\u00020\u0012¢\u0006\u0004\bS\u0010<J\u000f\u0010T\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bV\u0010UJ\u000f\u0010W\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bW\u0010UR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010X\u0012\u0004\b\\\u0010]\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010[R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bO\u0010X\u0012\u0004\b`\u0010]\u001a\u0004\b^\u0010U\"\u0004\b_\u0010[R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\ba\u0010X\u0012\u0004\bd\u0010]\u001a\u0004\bb\u0010U\"\u0004\bc\u0010[R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bV\u0010X\u0012\u0004\bf\u0010]\u001a\u0004\b\"\u0010U\"\u0004\be\u0010[R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bg\u0010X\u0012\u0004\bj\u0010]\u001a\u0004\bh\u0010U\"\u0004\bi\u0010[R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bk\u0010X\u0012\u0004\bn\u0010]\u001a\u0004\bl\u0010U\"\u0004\bm\u0010[R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bo\u0010X\u0012\u0004\br\u0010]\u001a\u0004\bp\u0010U\"\u0004\bq\u0010[R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bb\u0010X\u0012\u0004\bu\u0010]\u001a\u0004\bs\u0010U\"\u0004\bt\u0010[R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bv\u0010w\u0012\u0004\b|\u0010]\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R+\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0004\b}\u0010X\u0012\u0005\b\u0080\u0001\u0010]\u001a\u0004\b~\u0010U\"\u0004\b\u007f\u0010[R-\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0005\b\u0081\u0001\u0010X\u0012\u0005\b\u0083\u0001\u0010]\u001a\u0004\bo\u0010U\"\u0005\b\u0082\u0001\u0010[R.\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0084\u0001\u0010X\u0012\u0005\b\u0087\u0001\u0010]\u001a\u0005\b\u0085\u0001\u0010U\"\u0005\b\u0086\u0001\u0010[R-\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\b^\u0010X\u0012\u0005\b\u008a\u0001\u0010]\u001a\u0005\b\u0088\u0001\u0010U\"\u0005\b\u0089\u0001\u0010[R-\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bW\u0010X\u0012\u0005\b\u008d\u0001\u0010]\u001a\u0005\b\u008b\u0001\u0010U\"\u0005\b\u008c\u0001\u0010[R1\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u0012\u0005\b\u0094\u0001\u0010]\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R0\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bT\u0010\u008f\u0001\u0012\u0005\b\u0097\u0001\u0010]\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001\"\u0006\b\u0096\u0001\u0010\u0093\u0001R0\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bs\u0010\u008f\u0001\u0012\u0005\b\u009a\u0001\u0010]\u001a\u0006\b\u0098\u0001\u0010\u0091\u0001\"\u0006\b\u0099\u0001\u0010\u0093\u0001R-\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bl\u0010X\u0012\u0005\b\u009d\u0001\u0010]\u001a\u0005\b\u009b\u0001\u0010U\"\u0005\b\u009c\u0001\u0010[R0\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bx\u0010\u008f\u0001\u0012\u0005\b \u0001\u0010]\u001a\u0006\b\u009e\u0001\u0010\u0091\u0001\"\u0006\b\u009f\u0001\u0010\u0093\u0001R/\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bp\u0010\u008f\u0001\u0012\u0005\b¢\u0001\u0010]\u001a\u0005\bg\u0010\u0091\u0001\"\u0006\b¡\u0001\u0010\u0093\u0001R.\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b£\u0001\u0010X\u0012\u0005\b¥\u0001\u0010]\u001a\u0005\b\u008e\u0001\u0010U\"\u0005\b¤\u0001\u0010[R-\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\b\"\u0010w\u0012\u0005\b§\u0001\u0010]\u001a\u0005\b\u0084\u0001\u0010y\"\u0005\b¦\u0001\u0010{R0\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bY\u0010¨\u0001\u0012\u0005\b¬\u0001\u0010]\u001a\u0006\b£\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R0\u0010\u001d\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bh\u0010\u008f\u0001\u0012\u0005\b¯\u0001\u0010]\u001a\u0006\b\u00ad\u0001\u0010\u0091\u0001\"\u0006\b®\u0001\u0010\u0093\u0001R1\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b°\u0001\u0010\u008f\u0001\u0012\u0005\b³\u0001\u0010]\u001a\u0006\b±\u0001\u0010\u0091\u0001\"\u0006\b²\u0001\u0010\u0093\u0001R-\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0005\b´\u0001\u0010X\u0012\u0005\b¶\u0001\u0010]\u001a\u0004\bv\u0010U\"\u0005\bµ\u0001\u0010[R/\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bP\u0010·\u0001\u0012\u0005\b»\u0001\u0010]\u001a\u0005\ba\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R0\u0010\"\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bB\u0010·\u0001\u0012\u0005\b¾\u0001\u0010]\u001a\u0006\b¼\u0001\u0010¸\u0001\"\u0006\b½\u0001\u0010º\u0001R-\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bD\u0010X\u0012\u0005\bÀ\u0001\u0010]\u001a\u0005\b´\u0001\u0010U\"\u0005\b¿\u0001\u0010[R0\u0010$\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bR\u0010\u008f\u0001\u0012\u0005\bÃ\u0001\u0010]\u001a\u0006\bÁ\u0001\u0010\u0091\u0001\"\u0006\bÂ\u0001\u0010\u0093\u0001R0\u0010%\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b?\u0010\u008f\u0001\u0012\u0005\bÆ\u0001\u0010]\u001a\u0006\bÄ\u0001\u0010\u0091\u0001\"\u0006\bÅ\u0001\u0010\u0093\u0001R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\bA\u0010X\u0012\u0005\bÈ\u0001\u0010]\u001a\u0005\bÇ\u0001\u0010UR0\u0010'\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bF\u0010\u008f\u0001\u0012\u0005\bÊ\u0001\u0010]\u001a\u0006\b°\u0001\u0010\u0091\u0001\"\u0006\bÉ\u0001\u0010\u0093\u0001R,\u0010-\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bH\u0010X\u0012\u0005\bÌ\u0001\u0010]\u001a\u0004\b}\u0010U\"\u0005\bË\u0001\u0010[R#\u0010.\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\bK\u0010X\u001a\u0004\bk\u0010U\"\u0005\bÍ\u0001\u0010[R$\u0010/\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bI\u0010X\u001a\u0005\b\u0081\u0001\u0010U\"\u0005\bÎ\u0001\u0010[¨\u0006Ð\u0001"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "", "", "subType", "message", "docId", "subDocId", "tagDocId", "serviceId", "serviceName", "serviceIcon", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "serviceLink", "LI", "clientVersion", "VI", "VW", "VM", "", "forwardable", "verified", "bigChatBubble", "wideType", "ad", "bt", "referrer", "link", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusServiceSetting;", "serviceSetting", "lock", "adult", "info", "Lkotlinx/serialization/json/JsonElement;", "a", "v", "vendor", "pc", "alm", "installUrlParam", "test", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusServiceSetting;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "seen0", "seen1", "installUrl", "carouselType", "interactiveType", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusServiceSetting;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "Z", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "R", "()Z", "V", "Q", "E", "U", "F", "B", "K", "C", "T", "G", "O", "H", "J", "L", "I", "M", "P", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "b", "A", "N", "D", "S", "p", "()Ljava/lang/String;", "d", "n", "Ljava/lang/String;", "w", "Y", "(Ljava/lang/String;)V", "getSubType$annotations", "()V", "m", "X", "getMessage$annotations", "c", "h", "setDocId", "getDocId$annotations", "setSubDocId", "getSubDocId$annotations", "e", "x", "setTagDocId", "getTagDocId$annotations", "f", "r", "setServiceId", "getServiceId$annotations", "g", "t", "setServiceName", "getServiceName$annotations", "q", "setServiceIcon", "getServiceIcon$annotations", "i", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "s", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "setServiceLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "getServiceLink$annotations", "j", "getLI", "setLI", "getLI$annotations", "k", "setClientVersion", "getClientVersion$annotations", "l", "getVI", "setVI", "getVI$annotations", "getVW", "setVW", "getVW$annotations", "getVM", "setVM", "getVM$annotations", "o", "Ljava/lang/Boolean;", "getForwardable", "()Ljava/lang/Boolean;", "setForwardable", "(Ljava/lang/Boolean;)V", "getForwardable$annotations", "getVerified", "setVerified", "getVerified$annotations", "getBigChatBubble", "setBigChatBubble", "getBigChatBubble$annotations", "getWideType", "setWideType", "getWideType$annotations", "getAd", "setAd", "getAd$annotations", "setBt", "getBt$annotations", "u", "setReferrer", "getReferrer$annotations", "setLink", "getLink$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusServiceSetting;", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusServiceSetting;", "setServiceSetting", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusServiceSetting;)V", "getServiceSetting$annotations", "getLock", "setLock", "getLock$annotations", "y", "getAdult", "setAdult", "getAdult$annotations", "z", "setInfo", "getInfo$annotations", "Lkotlinx/serialization/json/JsonElement;", "()Lkotlinx/serialization/json/JsonElement;", "setA", "(Lkotlinx/serialization/json/JsonElement;)V", "getA$annotations", "getV", "setV", "getV$annotations", "setVendor", "getVendor$annotations", "getPc", "setPc", "getPc$annotations", "getAlm", "setAlm", "getAlm$annotations", "getInstallUrlParam", "getInstallUrlParam$annotations", "setTest", "getTest$annotations", "setInstallUrl", "getInstallUrl$annotations", "W", "setInteractiveType", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusLeverageInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int K = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public JsonElement a;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public JsonElement v;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public String vendor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Boolean pc;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Boolean alm;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final String installUrlParam;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Boolean test;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public String installUrl;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public String carouselType;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public String interactiveType;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String subType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String docId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String subDocId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String tagDocId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String serviceId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String serviceName;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String serviceIcon;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public PlusLink serviceLink;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String LI;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String clientVersion;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String VI;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String VW;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public String VM;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Boolean forwardable;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Boolean verified;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Boolean bigChatBubble;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public String wideType;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Boolean ad;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Boolean bt;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public String referrer;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public PlusLink link;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public PlusServiceSetting serviceSetting;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Boolean lock;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Boolean adult;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public String info;

    /* JADX INFO: compiled from: PlusLeverageInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusLeverageInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlusLeverageInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 1, null);
    }

    @JvmStatic
    public static final /* synthetic */ void Z(PlusLeverageInfo self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.subType != null) {
            output.z(serialDesc, 0, Y0.a, self.subType);
        }
        if (output.o(serialDesc, 1) || self.message != null) {
            output.z(serialDesc, 1, Y0.a, self.message);
        }
        if (output.o(serialDesc, 2) || self.docId != null) {
            output.z(serialDesc, 2, Y0.a, self.docId);
        }
        if (output.o(serialDesc, 3) || self.subDocId != null) {
            output.z(serialDesc, 3, Y0.a, self.subDocId);
        }
        if (output.o(serialDesc, 4) || self.tagDocId != null) {
            output.z(serialDesc, 4, Y0.a, self.tagDocId);
        }
        if (output.o(serialDesc, 5) || self.serviceId != null) {
            output.z(serialDesc, 5, Y0.a, self.serviceId);
        }
        if (output.o(serialDesc, 6) || self.serviceName != null) {
            output.z(serialDesc, 6, Y0.a, self.serviceName);
        }
        if (output.o(serialDesc, 7) || self.serviceIcon != null) {
            output.z(serialDesc, 7, Y0.a, self.serviceIcon);
        }
        if (output.o(serialDesc, 8) || self.serviceLink != null) {
            output.z(serialDesc, 8, PlusLink.a.a, self.serviceLink);
        }
        if (output.o(serialDesc, 9) || self.LI != null) {
            output.z(serialDesc, 9, Y0.a, self.LI);
        }
        if (output.o(serialDesc, 10) || self.clientVersion != null) {
            output.z(serialDesc, 10, Y0.a, self.clientVersion);
        }
        if (output.o(serialDesc, 11) || self.VI != null) {
            output.z(serialDesc, 11, Y0.a, self.VI);
        }
        if (output.o(serialDesc, 12) || self.VW != null) {
            output.z(serialDesc, 12, Y0.a, self.VW);
        }
        if (output.o(serialDesc, 13) || self.VM != null) {
            output.z(serialDesc, 13, Y0.a, self.VM);
        }
        if (output.o(serialDesc, 14) || self.forwardable != null) {
            output.z(serialDesc, 14, i.a, self.forwardable);
        }
        if (output.o(serialDesc, 15) || self.verified != null) {
            output.z(serialDesc, 15, i.a, self.verified);
        }
        if (output.o(serialDesc, 16) || self.bigChatBubble != null) {
            output.z(serialDesc, 16, i.a, self.bigChatBubble);
        }
        if (output.o(serialDesc, 17) || self.wideType != null) {
            output.z(serialDesc, 17, Y0.a, self.wideType);
        }
        if (output.o(serialDesc, 18) || self.ad != null) {
            output.z(serialDesc, 18, i.a, self.ad);
        }
        if (output.o(serialDesc, 19) || self.bt != null) {
            output.z(serialDesc, 19, i.a, self.bt);
        }
        if (output.o(serialDesc, 20) || self.referrer != null) {
            output.z(serialDesc, 20, Y0.a, self.referrer);
        }
        if (output.o(serialDesc, 21) || self.link != null) {
            output.z(serialDesc, 21, PlusLink.a.a, self.link);
        }
        if (output.o(serialDesc, 22) || self.serviceSetting != null) {
            output.z(serialDesc, 22, PlusServiceSetting.a.a, self.serviceSetting);
        }
        if (output.o(serialDesc, 23) || self.lock != null) {
            output.z(serialDesc, 23, i.a, self.lock);
        }
        if (output.o(serialDesc, 24) || self.adult != null) {
            output.z(serialDesc, 24, i.a, self.adult);
        }
        if (output.o(serialDesc, 25) || self.info != null) {
            output.z(serialDesc, 25, Y0.a, self.info);
        }
        if (output.o(serialDesc, 26) || self.a != null) {
            output.z(serialDesc, 26, r.a, self.a);
        }
        if (output.o(serialDesc, 27) || self.v != null) {
            output.z(serialDesc, 27, r.a, self.v);
        }
        if (output.o(serialDesc, 28) || self.vendor != null) {
            output.z(serialDesc, 28, Y0.a, self.vendor);
        }
        if (output.o(serialDesc, 29) || self.pc != null) {
            output.z(serialDesc, 29, i.a, self.pc);
        }
        if (output.o(serialDesc, 30) || self.alm != null) {
            output.z(serialDesc, 30, i.a, self.alm);
        }
        if (output.o(serialDesc, 31) || self.test != null) {
            output.z(serialDesc, 31, i.a, self.test);
        }
        if (output.o(serialDesc, 32) || !Intrinsics.e(self.j(), self.installUrlParam)) {
            output.z(serialDesc, 32, Y0.a, self.j());
        }
        if (output.o(serialDesc, 33) || !Intrinsics.e(self.carouselType, "")) {
            output.n(serialDesc, 33, self.carouselType);
        }
        if (!output.o(serialDesc, 34) && Intrinsics.e(self.interactiveType, "")) {
            return;
        }
        output.n(serialDesc, 34, self.interactiveType);
    }

    public final boolean A() {
        PlusLink plusLink;
        String str = this.message;
        return !(str == null || StringsKt__StringsKt.z0(str)) || ((plusLink = this.link) != null && plusLink.isValid());
    }

    public final boolean B() {
        if (T()) {
            return false;
        }
        Boolean bool = this.bt;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2)) {
            return false;
        }
        return Intrinsics.e(this.ad, bool2);
    }

    public final boolean C() {
        return Intrinsics.e(this.adult, Boolean.TRUE);
    }

    public final boolean D() {
        return Intrinsics.e(this.alm, Boolean.TRUE) || Intrinsics.e(this.serviceId, "plusfriend_alimtalk") || Intrinsics.e(this.serviceId, "inhouse_alimtalk");
    }

    public final boolean E() {
        return Intrinsics.e(this.bigChatBubble, Boolean.TRUE);
    }

    public final boolean F() {
        if (T()) {
            return false;
        }
        return Intrinsics.e(this.bt, Boolean.TRUE);
    }

    public final boolean G() {
        return s.J(this.subType, "carousel", true);
    }

    public final boolean H() {
        return !StringsKt__StringsKt.z0(this.carouselType);
    }

    public final boolean I() {
        return EnumC1821a.INSTANCE.c(this) == EnumC1821a.COVER_AGE;
    }

    public final boolean J() {
        return CollectionsKt.listOf(new EnumC1821a[]{EnumC1821a.UPDATE, EnumC1821a.OMIT, EnumC1821a.ILLEGAL}).contains(EnumC1821a.INSTANCE.c(this));
    }

    public final boolean K() {
        return Intrinsics.e(this.lock, Boolean.TRUE);
    }

    public final boolean L() {
        return EnumC1821a.INSTANCE.c(this) == EnumC1821a.LOCK;
    }

    public final boolean M() {
        return false;
    }

    public final boolean N() {
        return !Intrinsics.e(this.pc, Boolean.FALSE);
    }

    public final boolean O() {
        return s.J(this.subType, "quiz", true);
    }

    public final boolean P() {
        return Intrinsics.e(this.serviceId, "sharp");
    }

    public final boolean Q() {
        if (T()) {
            return false;
        }
        return PlusListContent.b.INSTANCE.a(this.wideType);
    }

    public final boolean R() {
        String str;
        String str2;
        String str3;
        String str4 = this.subType;
        return (str4 == null || StringsKt__StringsKt.z0(str4) || (str = this.message) == null || StringsKt__StringsKt.z0(str) || (str2 = this.serviceId) == null || StringsKt__StringsKt.z0(str2) || (str3 = this.docId) == null || StringsKt__StringsKt.z0(str3)) ? false : true;
    }

    public final boolean S() {
        return D() || Intrinsics.e(this.bt, Boolean.TRUE) || Intrinsics.e(this.serviceId, "plusfriend_direct") || Intrinsics.e(this.serviceId, "plusfriend_addchmsgweb") || Intrinsics.e(this.serviceId, "plusfriend_addchmsgapp");
    }

    public final boolean T() {
        Boolean bool = this.verified;
        Boolean bool2 = Boolean.TRUE;
        return Intrinsics.e(bool, bool2) || Intrinsics.e(this.alm, bool2);
    }

    public final boolean U() {
        if (T()) {
            return false;
        }
        return PlusListContent.b.INSTANCE.a(this.wideType);
    }

    public final boolean V() {
        if (T()) {
            return false;
        }
        return Intrinsics.e(this.bigChatBubble, Boolean.TRUE);
    }

    public final void W(String str) {
        Intrinsics.j(str, "<set-?>");
        this.carouselType = str;
    }

    public final void X(String str) {
        this.message = str;
    }

    public final void Y(String str) {
        this.subType = str;
    }

    public final PlusLeverageInfo a(String subType) {
        Intrinsics.j(subType, "subType");
        String str = this.message;
        String str2 = this.serviceId;
        String str3 = null;
        String str4 = null;
        PlusLink plusLink = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str9 = null;
        Boolean bool3 = null;
        PlusServiceSetting plusServiceSetting = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        String str10 = null;
        JsonElement jsonElement = null;
        JsonElement jsonElement2 = null;
        Boolean bool6 = null;
        Boolean bool7 = null;
        PlusLeverageInfo plusLeverageInfo = new PlusLeverageInfo(subType, str, this.docId, this.subDocId, this.tagDocId, str2, str3, str4, plusLink, str5, this.clientVersion, str6, str7, str8, this.forwardable, bool, bool2, str9, this.ad, bool3, this.referrer, this.link, plusServiceSetting, bool4, bool5, str10, jsonElement, jsonElement2, this.vendor, bool6, bool7, j(), null, 1875622848, 1, null);
        plusLeverageInfo.carouselType = this.carouselType;
        return plusLeverageInfo;
    }

    public final PlusLeverageInfo b(String subType) {
        Intrinsics.j(subType, "subType");
        String str = this.message;
        String str2 = this.serviceId;
        String str3 = null;
        String str4 = null;
        PlusLink plusLink = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str9 = null;
        Boolean bool3 = null;
        PlusServiceSetting plusServiceSetting = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        String str10 = null;
        JsonElement jsonElement = null;
        JsonElement jsonElement2 = null;
        Boolean bool6 = null;
        Boolean bool7 = null;
        PlusLeverageInfo plusLeverageInfo = new PlusLeverageInfo(subType, str, this.docId, this.subDocId, this.tagDocId, str2, str3, str4, plusLink, str5, this.clientVersion, str6, str7, str8, this.forwardable, bool, bool2, str9, this.ad, bool3, this.referrer, this.link, plusServiceSetting, bool4, bool5, str10, jsonElement, jsonElement2, this.vendor, bool6, bool7, j(), null, 1875622848, 1, null);
        String str11 = this.subType;
        if (str11 == null) {
            str11 = "";
        }
        plusLeverageInfo.interactiveType = str11;
        return plusLeverageInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final JsonElement getA() {
        return this.a;
    }

    public final String d() {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveP;
        String str = this.vendor;
        if (str == null || (jsonElement = (JsonElement) ((JsonObject) z.c(z.a, (kotlinx.serialization.modules.d) null, 1, (Object) null).c(JsonObject.Companion.serializer(), str)).get("autoLanding")) == null || (jsonPrimitiveP = k.p(jsonElement)) == null) {
            return null;
        }
        return k.g(jsonPrimitiveP);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getBt() {
        return this.bt;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCarouselType() {
        return this.carouselType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    public final String j() {
        PlusLink plusLink = this.link;
        if (plusLink != null) {
            String la = plusLink.getLa();
            String la2 = (la == null || StringsKt__StringsKt.z0(la)) ? this.installUrl : plusLink.getLa();
            if (la2 != null) {
                return la2;
            }
        }
        return this.installUrl;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getInteractiveType() {
        return this.interactiveType;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final String n() {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveP;
        String str = this.vendor;
        if (str == null || (jsonElement = (JsonElement) ((JsonObject) z.c(z.a, (kotlinx.serialization.modules.d) null, 1, (Object) null).c(JsonObject.Companion.serializer(), str)).get("messageId")) == null || (jsonPrimitiveP = k.p(jsonElement)) == null) {
            return null;
        }
        return k.g(jsonPrimitiveP);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    public final String p() {
        String str = this.vendor;
        if (str != null) {
            JsonObject jsonObject = (JsonObject) z.c(z.a, (kotlinx.serialization.modules.d) null, 1, (Object) null).c(JsonObject.Companion.serializer(), str);
            if (jsonObject.containsKey("sendId")) {
                try {
                    JsonElement jsonElement = (JsonElement) jsonObject.get("sendId");
                    if (jsonElement != null) {
                        return k.g(k.p(jsonElement));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getServiceIcon() {
        return this.serviceIcon;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final PlusLink getServiceLink() {
        return this.serviceLink;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getServiceName() {
        return this.serviceName;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final PlusServiceSetting getServiceSetting() {
        return this.serviceSetting;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getSubDocId() {
        return this.subDocId;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getTagDocId() {
        return this.tagDocId;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Boolean getTest() {
        return this.test;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    public /* synthetic */ PlusLeverageInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PlusLink plusLink, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, Boolean bool3, String str14, Boolean bool4, Boolean bool5, String str15, PlusLink plusLink2, PlusServiceSetting plusServiceSetting, Boolean bool6, Boolean bool7, String str16, JsonElement jsonElement, JsonElement jsonElement2, String str17, Boolean bool8, Boolean bool9, Boolean bool10, String str18, String str19, String str20, T0 t0) {
        if ((i & 1) == 0) {
            this.subType = null;
        } else {
            this.subType = str;
        }
        if ((i & 2) == 0) {
            this.message = null;
        } else {
            this.message = str2;
        }
        if ((i & 4) == 0) {
            this.docId = null;
        } else {
            this.docId = str3;
        }
        if ((i & 8) == 0) {
            this.subDocId = null;
        } else {
            this.subDocId = str4;
        }
        if ((i & 16) == 0) {
            this.tagDocId = null;
        } else {
            this.tagDocId = str5;
        }
        if ((i & 32) == 0) {
            this.serviceId = null;
        } else {
            this.serviceId = str6;
        }
        if ((i & 64) == 0) {
            this.serviceName = null;
        } else {
            this.serviceName = str7;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.serviceIcon = null;
        } else {
            this.serviceIcon = str8;
        }
        if ((i & 256) == 0) {
            this.serviceLink = null;
        } else {
            this.serviceLink = plusLink;
        }
        if ((i & 512) == 0) {
            this.LI = null;
        } else {
            this.LI = str9;
        }
        if ((i & 1024) == 0) {
            this.clientVersion = null;
        } else {
            this.clientVersion = str10;
        }
        if ((i & 2048) == 0) {
            this.VI = null;
        } else {
            this.VI = str11;
        }
        if ((i & 4096) == 0) {
            this.VW = null;
        } else {
            this.VW = str12;
        }
        if ((i & 8192) == 0) {
            this.VM = null;
        } else {
            this.VM = str13;
        }
        if ((i & c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.forwardable = null;
        } else {
            this.forwardable = bool;
        }
        if ((32768 & i) == 0) {
            this.verified = null;
        } else {
            this.verified = bool2;
        }
        if ((65536 & i) == 0) {
            this.bigChatBubble = null;
        } else {
            this.bigChatBubble = bool3;
        }
        if ((131072 & i) == 0) {
            this.wideType = null;
        } else {
            this.wideType = str14;
        }
        if ((262144 & i) == 0) {
            this.ad = null;
        } else {
            this.ad = bool4;
        }
        if ((524288 & i) == 0) {
            this.bt = null;
        } else {
            this.bt = bool5;
        }
        if ((1048576 & i) == 0) {
            this.referrer = null;
        } else {
            this.referrer = str15;
        }
        if ((2097152 & i) == 0) {
            this.link = null;
        } else {
            this.link = plusLink2;
        }
        if ((4194304 & i) == 0) {
            this.serviceSetting = null;
        } else {
            this.serviceSetting = plusServiceSetting;
        }
        if ((8388608 & i) == 0) {
            this.lock = null;
        } else {
            this.lock = bool6;
        }
        if ((16777216 & i) == 0) {
            this.adult = null;
        } else {
            this.adult = bool7;
        }
        if ((33554432 & i) == 0) {
            this.info = null;
        } else {
            this.info = str16;
        }
        if ((67108864 & i) == 0) {
            this.a = null;
        } else {
            this.a = jsonElement;
        }
        if ((134217728 & i) == 0) {
            this.v = null;
        } else {
            this.v = jsonElement2;
        }
        if ((268435456 & i) == 0) {
            this.vendor = null;
        } else {
            this.vendor = str17;
        }
        if ((536870912 & i) == 0) {
            this.pc = null;
        } else {
            this.pc = bool8;
        }
        if ((1073741824 & i) == 0) {
            this.alm = null;
        } else {
            this.alm = bool9;
        }
        this.installUrlParam = null;
        if ((i & Integer.MIN_VALUE) == 0) {
            this.test = null;
        } else {
            this.test = bool10;
        }
        if ((i2 & 1) == 0) {
            this.installUrl = null;
        } else {
            this.installUrl = str18;
        }
        if ((i2 & 2) == 0) {
            this.carouselType = "";
        } else {
            this.carouselType = str19;
        }
        if ((i2 & 4) == 0) {
            this.interactiveType = "";
        } else {
            this.interactiveType = str20;
        }
    }

    public PlusLeverageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PlusLink plusLink, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, Boolean bool3, String str14, Boolean bool4, Boolean bool5, String str15, PlusLink plusLink2, PlusServiceSetting plusServiceSetting, Boolean bool6, Boolean bool7, String str16, JsonElement jsonElement, JsonElement jsonElement2, String str17, Boolean bool8, Boolean bool9, String str18, Boolean bool10) {
        this.subType = str;
        this.message = str2;
        this.docId = str3;
        this.subDocId = str4;
        this.tagDocId = str5;
        this.serviceId = str6;
        this.serviceName = str7;
        this.serviceIcon = str8;
        this.serviceLink = plusLink;
        this.LI = str9;
        this.clientVersion = str10;
        this.VI = str11;
        this.VW = str12;
        this.VM = str13;
        this.forwardable = bool;
        this.verified = bool2;
        this.bigChatBubble = bool3;
        this.wideType = str14;
        this.ad = bool4;
        this.bt = bool5;
        this.referrer = str15;
        this.link = plusLink2;
        this.serviceSetting = plusServiceSetting;
        this.lock = bool6;
        this.adult = bool7;
        this.info = str16;
        this.a = jsonElement;
        this.v = jsonElement2;
        this.vendor = str17;
        this.pc = bool8;
        this.alm = bool9;
        this.installUrlParam = str18;
        this.test = bool10;
        this.installUrl = str18;
        this.carouselType = "";
        this.interactiveType = "";
    }

    public /* synthetic */ PlusLeverageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, PlusLink plusLink, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, Boolean bool3, String str14, Boolean bool4, Boolean bool5, String str15, PlusLink plusLink2, PlusServiceSetting plusServiceSetting, Boolean bool6, Boolean bool7, String str16, JsonElement jsonElement, JsonElement jsonElement2, String str17, Boolean bool8, Boolean bool9, String str18, Boolean bool10, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str8, (i & 256) != 0 ? null : plusLink, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : str13, (i & c.DELETED_ALL_CHAT_TYPE) != 0 ? null : bool, (i & c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : bool2, (i & 65536) != 0 ? null : bool3, (i & 131072) != 0 ? null : str14, (i & 262144) != 0 ? null : bool4, (i & 524288) != 0 ? null : bool5, (i & 1048576) != 0 ? null : str15, (i & 2097152) != 0 ? null : plusLink2, (i & 4194304) != 0 ? null : plusServiceSetting, (i & 8388608) != 0 ? null : bool6, (i & 16777216) != 0 ? null : bool7, (i & 33554432) != 0 ? null : str16, (i & 67108864) != 0 ? null : jsonElement, (i & 134217728) != 0 ? null : jsonElement2, (i & c.SECRET_CHAT_TYPE) != 0 ? null : str17, (i & 536870912) != 0 ? null : bool8, (i & 1073741824) != 0 ? null : bool9, (i & Integer.MIN_VALUE) != 0 ? null : str18, (i2 & 1) != 0 ? null : bool10);
    }
}
