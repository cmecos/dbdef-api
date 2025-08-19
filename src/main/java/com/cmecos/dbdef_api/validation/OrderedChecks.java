package com.cmecos.dbdef_api.validation;

import jakarta.validation.GroupSequence;

/**
 * This interface defines the order of validation checks.
 * It uses JSR-303/JSR-380 validation groups to specify the sequence in which
 * different validation groups should be executed.
 * 
 * @author CMS
 * @version 1.0.0
 */
@GroupSequence({ CheckFirst.class, CheckSecond.class, CheckThird.class })
public interface OrderedChecks {}
