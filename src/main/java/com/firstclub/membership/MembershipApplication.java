package com.firstclub.membership;

import com.firstclub.membership.resources.MembershipPlanResource;
import com.firstclub.membership.resources.MembershipTierResource;
import com.firstclub.membership.resources.SubscriptionResource;
import com.firstclub.membership.resources.UserActivityResource;
import com.firstclub.membership.catalog.MembershipCatalog;
import com.firstclub.membership.catalog.MembershipCatalogFactory;
import com.firstclub.membership.exception.MembershipExceptionMapper;
import com.firstclub.membership.repository.InMemorySubscriptionRepository;
import com.firstclub.membership.repository.InMemoryUserActivityRepository;
import com.firstclub.membership.repository.SubscriptionRepository;
import com.firstclub.membership.repository.UserActivityRepository;
import com.firstclub.membership.service.MembershipPlanService;
import com.firstclub.membership.service.SubscriptionService;
import com.firstclub.membership.service.TierEvaluationService;
import com.firstclub.membership.service.UserActivityService;
import com.firstclub.membership.tier.TierEvaluator;
import io.dropwizard.Application;
import io.dropwizard.setup.Bootstrap;
import io.dropwizard.setup.Environment;

public class MembershipApplication extends Application<MembershipConfiguration> {

    public static void main(String[] args) throws Exception {
        new MembershipApplication().run(args);
    }

    @Override
    public String getName() {
        return "membership-program";
    }

    @Override
    public void initialize(Bootstrap<MembershipConfiguration> bootstrap) {
    }

    @Override
    public void run(MembershipConfiguration configuration, Environment environment) {
        MembershipCatalog catalog = MembershipCatalogFactory.fromConfig(configuration.getMembershipCatalog());

        SubscriptionRepository subscriptionRepository = new InMemorySubscriptionRepository();
        UserActivityRepository userActivityRepository = new InMemoryUserActivityRepository();
        TierEvaluator tierEvaluator = new TierEvaluator(catalog);

        MembershipPlanService planService = new MembershipPlanService(catalog);
        UserActivityService userActivityService = new UserActivityService(userActivityRepository);
        TierEvaluationService tierEvaluationService = new TierEvaluationService(tierEvaluator, userActivityRepository);
        SubscriptionService subscriptionService = new SubscriptionService(catalog, subscriptionRepository, tierEvaluationService);

        environment.jersey().register(new MembershipExceptionMapper());
        environment.jersey().register(new MembershipPlanResource(planService));
        environment.jersey().register(new MembershipTierResource(planService));
        environment.jersey().register(new SubscriptionResource(subscriptionService));
        environment.jersey().register(new UserActivityResource(userActivityService, tierEvaluationService));
    }
}
