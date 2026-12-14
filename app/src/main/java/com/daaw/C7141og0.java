package com.daaw;

import com.daaw.AbstractC0304Ac0;
import com.daaw.AbstractC5278i10;
import com.daaw.AbstractC5636jJ0;
import com.daaw.C1168Ii;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.daaw.og0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C7141og0 {
    public final b defaultMethodConfig;
    public final Map serviceMethodMap;
    public final Map serviceMap;
    public final AbstractC5636jJ0.C retryThrottling;
    public final Object loadBalancingConfig;
    public final Map f;

    /* JADX INFO: renamed from: com.daaw.og0$b */
    public static final class b {
        public static final C1168Ii.c g = C1168Ii.c.b("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
        public final Long timeoutNanos;
        public final Boolean waitForReady;
        public final Integer maxInboundMessageSize;
        public final Integer maxOutboundMessageSize;
        public final C6485mJ0 retryPolicy;
        public final LV hedgingPolicy;

        public b(Map map, boolean z, int i, int i2) {
            this.timeoutNanos = AbstractC3983dQ0.w(map);
            this.waitForReady = AbstractC3983dQ0.x(map);
            Integer numL = AbstractC3983dQ0.l(map);
            this.maxInboundMessageSize = numL;
            if (numL != null) {
                AbstractC7785qy0.j(numL.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numL);
            }
            Integer numK = AbstractC3983dQ0.k(map);
            this.maxOutboundMessageSize = numK;
            if (numK != null) {
                AbstractC7785qy0.j(numK.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numK);
            }
            Map mapR = z ? AbstractC3983dQ0.r(map) : null;
            this.retryPolicy = mapR == null ? null : b(mapR, i);
            Map mapD = z ? AbstractC3983dQ0.d(map) : null;
            this.hedgingPolicy = mapD != null ? a(mapD, i2) : null;
        }

        public static LV a(Map map, int i) {
            int iIntValue = ((Integer) AbstractC7785qy0.o(AbstractC3983dQ0.h(map), "maxAttempts cannot be empty")).intValue();
            AbstractC7785qy0.h(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i);
            long jLongValue = ((Long) AbstractC7785qy0.o(AbstractC3983dQ0.c(map), "hedgingDelay cannot be empty")).longValue();
            AbstractC7785qy0.i(jLongValue >= 0, "hedgingDelay must not be negative: %s", jLongValue);
            return new LV(iMin, jLongValue, AbstractC3983dQ0.p(map));
        }

        public static C6485mJ0 b(Map map, int i) {
            int iIntValue = ((Integer) AbstractC7785qy0.o(AbstractC3983dQ0.i(map), "maxAttempts cannot be empty")).intValue();
            AbstractC7785qy0.h(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i);
            long jLongValue = ((Long) AbstractC7785qy0.o(AbstractC3983dQ0.e(map), "initialBackoff cannot be empty")).longValue();
            AbstractC7785qy0.i(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            long jLongValue2 = ((Long) AbstractC7785qy0.o(AbstractC3983dQ0.j(map), "maxBackoff cannot be empty")).longValue();
            AbstractC7785qy0.i(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double d = (Double) AbstractC7785qy0.o(AbstractC3983dQ0.a(map), "backoffMultiplier cannot be empty");
            double dDoubleValue = d.doubleValue();
            AbstractC7785qy0.j(dDoubleValue > 0.0d, "backoffMultiplier must be greater than 0: %s", d);
            Long lQ = AbstractC3983dQ0.q(map);
            AbstractC7785qy0.j(lQ == null || lQ.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lQ);
            Set setS = AbstractC3983dQ0.s(map);
            AbstractC7785qy0.e((lQ == null && setS.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            return new C6485mJ0(iMin, jLongValue, jLongValue2, dDoubleValue, lQ, setS);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return AbstractC8301sp0.a(this.timeoutNanos, bVar.timeoutNanos) && AbstractC8301sp0.a(this.waitForReady, bVar.waitForReady) && AbstractC8301sp0.a(this.maxInboundMessageSize, bVar.maxInboundMessageSize) && AbstractC8301sp0.a(this.maxOutboundMessageSize, bVar.maxOutboundMessageSize) && AbstractC8301sp0.a(this.retryPolicy, bVar.retryPolicy) && AbstractC8301sp0.a(this.hedgingPolicy, bVar.hedgingPolicy);
        }

        public int hashCode() {
            return AbstractC8301sp0.b(this.timeoutNanos, this.waitForReady, this.maxInboundMessageSize, this.maxOutboundMessageSize, this.retryPolicy, this.hedgingPolicy);
        }

        public String toString() {
            return AbstractC6329ll0.b(this).d("timeoutNanos", this.timeoutNanos).d("waitForReady", this.waitForReady).d("maxInboundMessageSize", this.maxInboundMessageSize).d("maxOutboundMessageSize", this.maxOutboundMessageSize).d("retryPolicy", this.retryPolicy).d("hedgingPolicy", this.hedgingPolicy).toString();
        }
    }

    /* JADX INFO: renamed from: com.daaw.og0$c */
    public static final class c extends AbstractC5278i10 {
        public final C7141og0 b;

        @Override // com.daaw.AbstractC5278i10
        public AbstractC5278i10.b a(AbstractC0304Ac0.f fVar) {
            return AbstractC5278i10.b.d().b(this.b).a();
        }

        public c(C7141og0 c7141og0) {
            this.b = c7141og0;
        }
    }

    public C7141og0(b bVar, Map map, Map map2, AbstractC5636jJ0.C c2, Object obj, Map map3) {
        this.defaultMethodConfig = bVar;
        this.serviceMethodMap = DesugarCollections.unmodifiableMap(new HashMap(map));
        this.serviceMap = DesugarCollections.unmodifiableMap(new HashMap(map2));
        this.retryThrottling = c2;
        this.loadBalancingConfig = obj;
        this.f = map3 != null ? DesugarCollections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public static C7141og0 a() {
        return new C7141og0(null, new HashMap(), new HashMap(), null, null, null);
    }

    public static C7141og0 b(Map map, boolean z, int i, int i2, Object obj) {
        AbstractC5636jJ0.C cV = z ? AbstractC3983dQ0.v(map) : null;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map mapB = AbstractC3983dQ0.b(map);
        List<Map> listM = AbstractC3983dQ0.m(map);
        if (listM == null) {
            return new C7141og0(null, map2, map3, cV, obj, mapB);
        }
        b bVar = null;
        for (Map map4 : listM) {
            b bVar2 = new b(map4, z, i, i2);
            List<Map> listO = AbstractC3983dQ0.o(map4);
            if (listO != null && !listO.isEmpty()) {
                for (Map map5 : listO) {
                    String strT = AbstractC3983dQ0.t(map5);
                    String strN = AbstractC3983dQ0.n(map5);
                    if (AbstractC7939rY0.a(strT)) {
                        AbstractC7785qy0.j(AbstractC7939rY0.a(strN), "missing service name for method %s", strN);
                        AbstractC7785qy0.j(bVar == null, "Duplicate default method config in service config %s", map);
                        bVar = bVar2;
                    } else if (AbstractC7939rY0.a(strN)) {
                        AbstractC7785qy0.j(!map3.containsKey(strT), "Duplicate service %s", strT);
                        map3.put(strT, bVar2);
                    } else {
                        String strB = C6882nk0.b(strT, strN);
                        AbstractC7785qy0.j(!map2.containsKey(strB), "Duplicate method name %s", strB);
                        map2.put(strB, bVar2);
                    }
                }
            }
        }
        return new C7141og0(bVar, map2, map3, cV, obj, mapB);
    }

    public AbstractC5278i10 c() {
        if (this.serviceMap.isEmpty() && this.serviceMethodMap.isEmpty() && this.defaultMethodConfig == null) {
            return null;
        }
        return new c();
    }

    public Map d() {
        return this.f;
    }

    public Object e() {
        return this.loadBalancingConfig;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7141og0.class == obj.getClass()) {
            C7141og0 c7141og0 = (C7141og0) obj;
            if (AbstractC8301sp0.a(this.defaultMethodConfig, c7141og0.defaultMethodConfig) && AbstractC8301sp0.a(this.serviceMethodMap, c7141og0.serviceMethodMap) && AbstractC8301sp0.a(this.serviceMap, c7141og0.serviceMap) && AbstractC8301sp0.a(this.retryThrottling, c7141og0.retryThrottling) && AbstractC8301sp0.a(this.loadBalancingConfig, c7141og0.loadBalancingConfig)) {
                return true;
            }
        }
        return false;
    }

    public b f(C6882nk0 c6882nk0) {
        b bVar = (b) this.serviceMethodMap.get(c6882nk0.c());
        if (bVar == null) {
            bVar = (b) this.serviceMap.get(c6882nk0.d());
        }
        return bVar == null ? this.defaultMethodConfig : bVar;
    }

    public AbstractC5636jJ0.C g() {
        return this.retryThrottling;
    }

    public int hashCode() {
        return AbstractC8301sp0.b(this.defaultMethodConfig, this.serviceMethodMap, this.serviceMap, this.retryThrottling, this.loadBalancingConfig);
    }

    public String toString() {
        return AbstractC6329ll0.b(this).d("defaultMethodConfig", this.defaultMethodConfig).d("serviceMethodMap", this.serviceMethodMap).d("serviceMap", this.serviceMap).d("retryThrottling", this.retryThrottling).d("loadBalancingConfig", this.loadBalancingConfig).toString();
    }
}
