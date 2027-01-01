package com.matrimony.Specification;

import com.matrimony.DTO.profile.ProfileSearchFilter;
import com.matrimony.Model.Enum.ActivityStatus;
import com.matrimony.Model.Enum.RegistrationStatus;
import com.matrimony.Model.QUserProfile;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.time.LocalDate;

public class ProfileQueryBuilder {

    public static Predicate buildPredicate(ProfileSearchFilter filter, Long currentUserId) {
        QUserProfile profile = QUserProfile.userProfile;
        BooleanBuilder builder = new BooleanBuilder();

        // 1. Exclude logged-in user & ensure account is ACTIVE and APPROVED
        if (currentUserId != null) {
            builder.and(profile.user.id.ne(currentUserId));
        }
        builder.and(profile.user.activity.eq(ActivityStatus.ACTIVE));
        builder.and(profile.user.status.eq(RegistrationStatus.APPROVED));

        // 2. Gender
        if (filter.getGender() != null) {
            builder.and(profile.user.gender.eq(filter.getGender()));
        }

        // 3. Age range (converted to dateOfBirth)
        if (filter.getMinAge() != null) {
            builder.and(profile.user.dateOfBirth.loe(LocalDate.now().minusYears(filter.getMinAge())));
        }
        if (filter.getMaxAge() != null) {
            builder.and(profile.user.dateOfBirth.gt(LocalDate.now().minusYears(filter.getMaxAge() + 1L)));
        }

        // 4. Height range
        if (filter.getMinHeightInCm() != null) {
            builder.and(profile.heightInCm.goe(filter.getMinHeightInCm()));
        }
        if (filter.getMaxHeightInCm() != null) {
            builder.and(profile.heightInCm.loe(filter.getMaxHeightInCm()));
        }

        // 5. Enums
        if (filter.getMaritalStatus() != null) {
            builder.and(profile.maritalStatus.eq(filter.getMaritalStatus()));
        }
        if (filter.getDiet() != null) {
            builder.and(profile.diet.eq(filter.getDiet()));
        }
        if (filter.getEducationLevel() != null) {
            builder.and(profile.educationLevel.eq(filter.getEducationLevel()));
        }

        // 6. Case-insensitive Strings
        if (hasText(filter.getReligion())) {
            builder.and(profile.religion.equalsIgnoreCase(filter.getReligion().trim()));
        }
        if (hasText(filter.getMotherTongue())) {
            builder.and(profile.motherTongue.equalsIgnoreCase(filter.getMotherTongue().trim()));
        }
        if (hasText(filter.getCountry())) {
            builder.and(profile.country.equalsIgnoreCase(filter.getCountry().trim()));
        }
        if (hasText(filter.getState())) {
            builder.and(profile.state.equalsIgnoreCase(filter.getState().trim()));
        }
        if (hasText(filter.getCity())) {
            builder.and(profile.city.equalsIgnoreCase(filter.getCity().trim()));
        }

        // 7. Minimum Annual Income
        if (filter.getMinAnnualIncome() != null) {
            builder.and(profile.annualIncome.goe(filter.getMinAnnualIncome()));
        }

        return builder;
    }

    private static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
