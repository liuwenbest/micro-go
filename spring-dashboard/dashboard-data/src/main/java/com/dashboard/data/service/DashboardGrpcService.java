package com.dashboard.data.service;

import com.dashboard.grpc.*;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class DashboardGrpcService extends DashboardServiceGrpc.DashboardServiceImplBase {

    @Override
    public void getCoreIndicators(GetCoreIndicatorsRequest request, StreamObserver<GetCoreIndicatorsResponse> responseObserver) {
        CoreIndicators data = CoreIndicators.newBuilder()
                .setRegisteredUsers(Indicator.newBuilder().setValue(10000).setChange(500).setChangeRate(5.26).build())
                .setAccountCount(Indicator.newBuilder().setValue(8000).setChange(300).setChangeRate(3.95).build())
                .setActiveUsers(Indicator.newBuilder().setValue(3000).setChange(-200).setChangeRate(-6.25).build())
                .setDepositUsers(Indicator.newBuilder().setValue(2000).setChange(150).setChangeRate(8.11).build())
                .setDepositAmount(Indicator.newBuilder().setValue(50000000).setChange(5000000).setChangeRate(11.11).build())
                .setStockTradeUsers(Indicator.newBuilder().setValue(1500).setChange(100).setChangeRate(7.14).build())
                .setStockTradeAmount(Indicator.newBuilder().setValue(30000000).setChange(2000000).setChangeRate(7.14).build())
                .setFundTradeUsers(Indicator.newBuilder().setValue(800).setChange(50).setChangeRate(6.67).build())
                .setFundTradeAmount(Indicator.newBuilder().setValue(10000000).setChange(500000).setChangeRate(5.26).build())
                .build();

        GetCoreIndicatorsResponse response = GetCoreIndicatorsResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getPerformance(GetPerformanceRequest request, StreamObserver<GetPerformanceResponse> responseObserver) {
        Performance data = Performance.newBuilder()
                .setStockRevenue(2000000).setFundRevenue(500000)
                .addRevenueStructure(RevenueItem.newBuilder().setName("佣金").setValue(1200000).build())
                .addRevenueStructure(RevenueItem.newBuilder().setName("平台费").setValue(400000).build())
                .addRevenueStructure(RevenueItem.newBuilder().setName("利息").setValue(300000).build())
                .addRevenueStructure(RevenueItem.newBuilder().setName("IPO手续费").setValue(100000).build())
                .addRevenueTrend(RevenueTrend.newBuilder().setMonth("2023-01").setStock(1800000).setFund(450000).build())
                .addRevenueTrend(RevenueTrend.newBuilder().setMonth("2023-02").setStock(1900000).setFund(480000).build())
                .addRevenueTrend(RevenueTrend.newBuilder().setMonth("2023-03").setStock(2000000).setFund(500000).build())
                .setRevenueChange(RevenueChange.newBuilder().setYoy(15.38).setMom(5.26).build())
                .setDepositNetGrowth(5000000)
                .addDepositTrend(DepositTrend.newBuilder().setMonth("2023-01").setValue(4000000).build())
                .addDepositTrend(DepositTrend.newBuilder().setMonth("2023-02").setValue(4500000).build())
                .addDepositTrend(DepositTrend.newBuilder().setMonth("2023-03").setValue(5000000).build())
                .setDepositWithdrawalRatio(1.5).build();

        GetPerformanceResponse response = GetPerformanceResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getCustomerDistribution(GetCustomerDistributionRequest request, StreamObserver<GetCustomerDistributionResponse> responseObserver) {
        CustomerDistribution.Builder dataBuilder = CustomerDistribution.newBuilder()
                .setDimension(request.getDimension());

        if ("age".equals(request.getDimension())) {
            dataBuilder
                .addDistribution(CustomerDistributionItem.newBuilder().setName("18-25岁").setValue(1000).setTotalAsset(5000000).setAvgAsset(5000).setAvgTradeAmount(2000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("26-35岁").setValue(3000).setTotalAsset(30000000).setAvgAsset(10000).setAvgTradeAmount(5000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("36-45岁").setValue(2500).setTotalAsset(37500000).setAvgAsset(15000).setAvgTradeAmount(8000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("46-55岁").setValue(1000).setTotalAsset(20000000).setAvgAsset(20000).setAvgTradeAmount(10000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("55岁以上").setValue(500).setTotalAsset(15000000).setAvgAsset(30000).setAvgTradeAmount(15000).build());
        } else if ("region".equals(request.getDimension())) {
            dataBuilder
                .addDistribution(CustomerDistributionItem.newBuilder().setName("中国大陆").setValue(6000).setTotalAsset(150000000).setAvgAsset(25000).setAvgTradeAmount(15000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("香港特别行政区").setValue(3000).setTotalAsset(150000000).setAvgAsset(50000).setAvgTradeAmount(25000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("其他地区").setValue(1000).setTotalAsset(55000000).setAvgAsset(55000).setAvgTradeAmount(20000).build());
        } else if ("job".equals(request.getDimension())) {
            dataBuilder
                .addDistribution(CustomerDistributionItem.newBuilder().setName("金融行业").setValue(3000).setTotalAsset(80000000).setAvgAsset(26667).setAvgTradeAmount(12000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("科技行业").setValue(2500).setTotalAsset(60000000).setAvgAsset(24000).setAvgTradeAmount(10000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("其他行业").setValue(4500).setTotalAsset(67500000).setAvgAsset(15000).setAvgTradeAmount(8000).build());
        } else if ("education".equals(request.getDimension())) {
            dataBuilder
                .addDistribution(CustomerDistributionItem.newBuilder().setName("本科").setValue(5000).setTotalAsset(100000000).setAvgAsset(20000).setAvgTradeAmount(10000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("硕士").setValue(3000).setTotalAsset(75000000).setAvgAsset(25000).setAvgTradeAmount(15000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("博士").setValue(1000).setTotalAsset(30000000).setAvgAsset(30000).setAvgTradeAmount(20000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("其他").setValue(1000).setTotalAsset(25000000).setAvgAsset(25000).setAvgTradeAmount(8000).build());
        } else if ("type".equals(request.getDimension())) {
            dataBuilder
                .addDistribution(CustomerDistributionItem.newBuilder().setName("个人客户").setValue(7000).setTotalAsset(140000000).setAvgAsset(20000).setAvgTradeAmount(10000).build())
                .addDistribution(CustomerDistributionItem.newBuilder().setName("机构客户").setValue(3000).setTotalAsset(90000000).setAvgAsset(30000).setAvgTradeAmount(50000).build());
        }

        GetCustomerDistributionResponse response = GetCustomerDistributionResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(dataBuilder.build()).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getCustomerBehavior(GetCustomerBehaviorRequest request, StreamObserver<GetCustomerBehaviorResponse> responseObserver) {
        CustomerBehavior data = CustomerBehavior.newBuilder()
                .setType(request.getType())
                .setIndustryAverage(75).setCompetitorAverage(78)
                .addTrend(CustomerBehaviorTrend.newBuilder().setQuarter("2022-Q1").setRetentionRate(85).setChurnRate(15).build())
                .addTrend(CustomerBehaviorTrend.newBuilder().setQuarter("2022-Q2").setRetentionRate(82).setChurnRate(18).build())
                .addTrend(CustomerBehaviorTrend.newBuilder().setQuarter("2022-Q3").setRetentionRate(80).setChurnRate(20).build())
                .addTrend(CustomerBehaviorTrend.newBuilder().setQuarter("2022-Q4").setRetentionRate(78).setChurnRate(22).build())
                .addTrend(CustomerBehaviorTrend.newBuilder().setQuarter("2023-Q1").setRetentionRate(80).setChurnRate(20).build())
                .build();

        GetCustomerBehaviorResponse response = GetCustomerBehaviorResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getStockTrade(GetStockTradeRequest request, StreamObserver<GetStockTradeResponse> responseObserver) {
        StockTrade data = StockTrade.newBuilder()
                .setType(request.getType())
                .addExecutionTime(ExecutionTime.newBuilder().setTime("9:30-10:30").setAvgTime(0.5).build())
                .addExecutionTime(ExecutionTime.newBuilder().setTime("10:30-11:30").setAvgTime(0.3).build())
                .addExecutionTime(ExecutionTime.newBuilder().setTime("13:30-14:30").setAvgTime(0.4).build())
                .addExecutionTime(ExecutionTime.newBuilder().setTime("14:30-15:30").setAvgTime(0.6).build())
                .addMarketComparison(MarketComparison.newBuilder().setMarket("港股").setAvgTime(0.4).build())
                .addMarketComparison(MarketComparison.newBuilder().setMarket("美股").setAvgTime(0.5).build())
                .build();

        GetStockTradeResponse response = GetStockTradeResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getFundTrade(GetFundTradeRequest request, StreamObserver<GetFundTradeResponse> responseObserver) {
        FundTrade data = FundTrade.newBuilder()
                .setType(request.getType())
                .addSalesByType(SalesByType.newBuilder().setType("股票型").setAmount(5000000).setCount(200).build())
                .addSalesByType(SalesByType.newBuilder().setType("债券型").setAmount(3000000).setCount(150).build())
                .addSalesByType(SalesByType.newBuilder().setType("混合型").setAmount(1500000).setCount(100).build())
                .addSalesByType(SalesByType.newBuilder().setType("货币型").setAmount(500000).setCount(50).build())
                .build();

        GetFundTradeResponse response = GetFundTradeResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getPIBasic(GetPIBasicRequest request, StreamObserver<GetPIBasicResponse> responseObserver) {
        PIBasic data = PIBasic.newBuilder()
                .setTotalUsers(500).setChange(50).setChangeRate(11.11).setTotalAsset(50000000)
                .addAssetDistribution(AssetDistribution.newBuilder().setName("港股").setValue(60).build())
                .addAssetDistribution(AssetDistribution.newBuilder().setName("美股").setValue(30).build())
                .addAssetDistribution(AssetDistribution.newBuilder().setName("基金").setValue(10).build())
                .addDemographics(Demographic.newBuilder().setJob("金融行业").setPercentage(40).setAvgAsset(150000).setAvgTradeFrequency(10).setAvgFundCount(5).build())
                .addDemographics(Demographic.newBuilder().setJob("科技行业").setPercentage(30).setAvgAsset(120000).setAvgTradeFrequency(8).setAvgFundCount(4).build())
                .addDemographics(Demographic.newBuilder().setJob("其他行业").setPercentage(30).setAvgAsset(80000).setAvgTradeFrequency(5).setAvgFundCount(3).build())
                .build();

        GetPIBasicResponse response = GetPIBasicResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getPIBehavior(GetPIBehaviorRequest request, StreamObserver<GetPIBehaviorResponse> responseObserver) {
        PIBehavior data = PIBehavior.newBuilder()
                .setType(request.getType())
                .setAvgTradeAmount(20000).setAvgTradeFrequency(10).setAvgHoldingPeriod(30)
                .addMoneyFlow(MoneyFlow.newBuilder().setFrom("科技行业").setTo("金融行业").setValue(5000000).build())
                .addMoneyFlow(MoneyFlow.newBuilder().setFrom("金融行业").setTo("消费行业").setValue(3000000).build())
                .build();

        GetPIBehaviorResponse response = GetPIBehaviorResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getAccountProcess(GetAccountProcessRequest request, StreamObserver<GetAccountProcessResponse> responseObserver) {
        AccountProcess data = AccountProcess.newBuilder()
                .addFunnel(FunnelStage.newBuilder().setStage("注册").setCount(1000).setConversion(100).build())
                .addFunnel(FunnelStage.newBuilder().setStage("身份验证").setCount(800).setConversion(80).build())
                .addFunnel(FunnelStage.newBuilder().setStage("风险评估").setCount(700).setConversion(87.5).build())
                .addFunnel(FunnelStage.newBuilder().setStage("签署协议").setCount(600).setConversion(85.7).build())
                .addFunnel(FunnelStage.newBuilder().setStage("开户成功").setCount(500).setConversion(83.3).build())
                .addStageTime(StageTime.newBuilder().setStage("注册").setAvgTime(2).setMedianTime(1.5).setP25Time(1).setP75Time(2.5).setMaxTime(5).build())
                .addStageTime(StageTime.newBuilder().setStage("身份验证").setAvgTime(5).setMedianTime(4).setP25Time(3).setP75Time(6).setMaxTime(10).build())
                .build();

        GetAccountProcessResponse response = GetAccountProcessResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getAccountException(GetAccountExceptionRequest request, StreamObserver<GetAccountExceptionResponse> responseObserver) {
        AccountException data = AccountException.newBuilder()
                .addExceptionTypes(ExceptionType.newBuilder().setType("身份验证失败").setCount(50).setPercentage(41.7).build())
                .addExceptionTypes(ExceptionType.newBuilder().setType("资料不完整").setCount(30).setPercentage(25).build())
                .addExceptionTypes(ExceptionType.newBuilder().setType("风险评估不通过").setCount(20).setPercentage(16.7).build())
                .addExceptionTypes(ExceptionType.newBuilder().setType("其他").setCount(20).setPercentage(16.7).build())
                .addExceptionStages(ExceptionStage.newBuilder().setStage("身份验证").setCount(50).build())
                .addExceptionStages(ExceptionStage.newBuilder().setStage("风险评估").setCount(30).build())
                .addExceptionStages(ExceptionStage.newBuilder().setStage("签署协议").setCount(10).build())
                .addExceptionHandling(ExceptionHandling.newBuilder().setType("身份验证失败").setAvgHandleTime(24).setMaxHandleTime(72).setSuccessRate(80).build())
                .addExceptionHandling(ExceptionHandling.newBuilder().setType("资料不完整").setAvgHandleTime(12).setMaxHandleTime(48).setSuccessRate(90).build())
                .build();

        GetAccountExceptionResponse response = GetAccountExceptionResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getIPOSubscription(GetIPOSubscriptionRequest request, StreamObserver<GetIPOSubscriptionResponse> responseObserver) {
        IPOSubscription data = IPOSubscription.newBuilder()
                .setTotalUsers(1000)
                .addUserDistribution(UserDistribution.newBuilder().setType("PI用户").setCount(400).setPercentage(40).build())
                .addUserDistribution(UserDistribution.newBuilder().setType("普通用户").setCount(600).setPercentage(60).build())
                .addSubscriptionAmount(SubscriptionAmount.newBuilder().setProject("项目A").setPiAmount(5000000).setRegularAmount(3000000).setTotalAmount(8000000).build())
                .addSubscriptionAmount(SubscriptionAmount.newBuilder().setProject("项目B").setPiAmount(3000000).setRegularAmount(2000000).setTotalAmount(5000000).build())
                .addSubscriptionMultiples(SubscriptionMultiple.newBuilder().setProject("项目A").setMultiple(10).build())
                .addSubscriptionMultiples(SubscriptionMultiple.newBuilder().setProject("项目B").setMultiple(8).build())
                .addSubscriptionMultiples(SubscriptionMultiple.newBuilder().setProject("项目C").setMultiple(12).build())
                .build();

        GetIPOSubscriptionResponse response = GetIPOSubscriptionResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getIPOAnaalysis(GetIPOAnaalysisRequest request, StreamObserver<GetIPOAnaalysisResponse> responseObserver) {
        IPOAnalysis data = IPOAnalysis.newBuilder()
                .addProjectPerformance(ProjectPerformance.newBuilder().setProject("项目A").setPriceChange(20).setAvgReturn(15).build())
                .addProjectPerformance(ProjectPerformance.newBuilder().setProject("项目B").setPriceChange(-5).setAvgReturn(-3).build())
                .addProjectPerformance(ProjectPerformance.newBuilder().setProject("项目C").setPriceChange(30).setAvgReturn(25).build())
                .addInfluenceFactors(InfluenceFactor.newBuilder().setFactor("市场环境").setCorrelation(0.8).build())
                .addInfluenceFactors(InfluenceFactor.newBuilder().setFactor("公司基本面").setCorrelation(0.9).build())
                .addInfluenceFactors(InfluenceFactor.newBuilder().setFactor("发行价格").setCorrelation(0.7).build())
                .addCompetitorComparison(CompetitorComparison.newBuilder().setCompetitor("竞争对手A").setSubscriptionUsers(800).setSubscriptionAmount(6000000).setMultiple(8).build())
                .addCompetitorComparison(CompetitorComparison.newBuilder().setCompetitor("竞争对手B").setSubscriptionUsers(1200).setSubscriptionAmount(9000000).setMultiple(11).build())
                .build();

        GetIPOAnaalysisResponse response = GetIPOAnaalysisResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getFinanceCustomer(GetFinanceCustomerRequest request, StreamObserver<GetFinanceCustomerResponse> responseObserver) {
        FinanceCustomer data = FinanceCustomer.newBuilder()
                .setTotalUsers(500)
                .addUserDistribution(UserDistribution.newBuilder().setType("PI用户").setCount(200).setPercentage(40).build())
                .addUserDistribution(UserDistribution.newBuilder().setType("普通用户").setCount(300).setPercentage(60).build())
                .setFinancingSize(FinancingSize.newBuilder().setAvgSize(100000).setMedianSize(80000).setP25Size(50000).setP75Size(150000).setMaxSize(500000).build())
                .addFinancingPurpose(FinancingPurpose.newBuilder().setPurpose("股票交易").setPercentage(70).build())
                .addFinancingPurpose(FinancingPurpose.newBuilder().setPurpose("基金投资").setPercentage(20).build())
                .addFinancingPurpose(FinancingPurpose.newBuilder().setPurpose("其他").setPercentage(10).build())
                .addRiskAssessment(RiskAssessment.newBuilder().setType("PI用户").setDefaultRate(0.5).setOverdueRate(1).build())
                .addRiskAssessment(RiskAssessment.newBuilder().setType("普通用户").setDefaultRate(2).setOverdueRate(3).build())
                .build();

        GetFinanceCustomerResponse response = GetFinanceCustomerResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getFinanceStock(GetFinanceStockRequest request, StreamObserver<GetFinanceStockResponse> responseObserver) {
        FinanceStock data = FinanceStock.newBuilder()
                .addHotStocks(HotStock.newBuilder().setStock("腾讯控股").setFinancingBalance(100000000).setMarketCapRatio(5).build())
                .addHotStocks(HotStock.newBuilder().setStock("阿里巴巴").setFinancingBalance(80000000).setMarketCapRatio(4).build())
                .addHotStocks(HotStock.newBuilder().setStock("美团").setFinancingBalance(60000000).setMarketCapRatio(3).build())
                .addFinancingTrend(FinancingTrend.newBuilder().setDate("2023-03-01").setBuyAmount(5000000).setSellAmount(3000000).build())
                .addFinancingTrend(FinancingTrend.newBuilder().setDate("2023-03-02").setBuyAmount(6000000).setSellAmount(4000000).build())
                .addFinancingTrend(FinancingTrend.newBuilder().setDate("2023-03-03").setBuyAmount(7000000).setSellAmount(5000000).build())
                .addMarginRatio(MarginRatio.newBuilder().setStock("腾讯控股").setRatio(2).setPriceVolatility(2).build())
                .addMarginRatio(MarginRatio.newBuilder().setStock("阿里巴巴").setRatio(1.8).setPriceVolatility(2.5).build())
                .build();

        GetFinanceStockResponse response = GetFinanceStockResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getDrilldownDetail(GetDrilldownDetailRequest request, StreamObserver<GetDrilldownDetailResponse> responseObserver) {
        DrilldownDetail.Builder dataBuilder = DrilldownDetail.newBuilder()
                .setTotal(100).setPage(request.getPage() > 0 ? request.getPage() : 1).setPageSize(request.getPageSize() > 0 ? request.getPageSize() : 10);

        dataBuilder
                .addList(DrilldownItem.newBuilder().setId("1").setCustomerId("C001").setName("张三").setAge(30).setRegion("北京").setAsset(100000).setTradeAmount(50000).build())
                .addList(DrilldownItem.newBuilder().setId("2").setCustomerId("C002").setName("李四").setAge(35).setRegion("上海").setAsset(150000).setTradeAmount(80000).build())
                .addList(DrilldownItem.newBuilder().setId("3").setCustomerId("C003").setName("王五").setAge(28).setRegion("广州").setAsset(80000).setTradeAmount(30000).build())
                .addList(DrilldownItem.newBuilder().setId("4").setCustomerId("C004").setName("赵六").setAge(42).setRegion("深圳").setAsset(200000).setTradeAmount(120000).build())
                .addList(DrilldownItem.newBuilder().setId("5").setCustomerId("C005").setName("钱七").setAge(38).setRegion("杭州").setAsset(120000).setTradeAmount(60000).build());

        GetDrilldownDetailResponse response = GetDrilldownDetailResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(dataBuilder.build()).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getDrilldownTrend(GetDrilldownTrendRequest request, StreamObserver<GetDrilldownTrendResponse> responseObserver) {
        DrilldownTrend data = DrilldownTrend.newBuilder()
                .setType(request.getType()).setName("活跃用户数")
                .addTrend(TrendItem.newBuilder().setDate("2023-01").setValue(2800).build())
                .addTrend(TrendItem.newBuilder().setDate("2023-02").setValue(2900).build())
                .addTrend(TrendItem.newBuilder().setDate("2023-03").setValue(3000).build())
                .build();

        GetDrilldownTrendResponse response = GetDrilldownTrendResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void login(LoginRequest request, StreamObserver<LoginResponse> responseObserver) {
        LoginData data = LoginData.newBuilder()
                .setToken("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VybmFtZSI6ImFkbWluIiwicm9sZSI6ImFkbWluIn0.signature")
                .setUser(User.newBuilder().setId("U001").setUsername(request.getUsername()).setRole("admin")
                        .addPermissions("dashboard:view").addPermissions("customer:view").addPermissions("trade:view").build())
                .build();

        LoginResponse response = LoginResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getAuthInfo(GetAuthInfoRequest request, StreamObserver<GetAuthInfoResponse> responseObserver) {
        User data = User.newBuilder()
                .setId("U001").setUsername("admin").setRole("admin")
                .addPermissions("dashboard:view").addPermissions("customer:view").addPermissions("trade:view").build();

        GetAuthInfoResponse response = GetAuthInfoResponse.newBuilder()
                .setCode(200).setMessage("Success").setData(data).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
