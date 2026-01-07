package com.project.ToEgypt.controllers;

import com.project.ToEgypt.models.Response;
import com.project.ToEgypt.models.dto.Attraction.AttractionCreateDTO;
import com.project.ToEgypt.models.dto.Attraction.AttractionUpdateDTO;
import com.project.ToEgypt.models.dto.Destination.DestinationCreateDTO;
import com.project.ToEgypt.models.dto.Destination.DestinationUpdateDTO;
import com.project.ToEgypt.models.dto.Event.EventCreateDTO;
import com.project.ToEgypt.models.dto.Event.EventUpdateDTO;
import com.project.ToEgypt.models.dto.Hotel.HotelCreateDTO;
import com.project.ToEgypt.models.dto.Hotel.HotelUpdateDTO;
import com.project.ToEgypt.models.dto.Tip.TipCreateDTO;
import com.project.ToEgypt.models.dto.Tip.TipUpdateDTO;
import com.project.ToEgypt.models.dto.Tip.TipCategoryCreateDTO;
import com.project.ToEgypt.models.dto.Tip.TipCategoryUpdateDTO;
import com.project.ToEgypt.models.dto.Activity.ActivityCreateDTO;
import com.project.ToEgypt.models.dto.Activity.ActivityUpdateDTO;
import com.project.ToEgypt.models.Entities.Contact;
import com.project.ToEgypt.services.*;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private DestinationService destinationService;
    private AttractionService attractionService;
    private EventService eventService;
    private HotelService hotelService;
    private TipsService tipsService;
    private TipCategoryService tipCategoryService;
    private ActivityService activityService;
    private ContactService contactService;

    public AdminController(DestinationService destinationService,
            AttractionService attractionService,
            EventService eventService,
            HotelService hotelService,
            TipsService tipsService,
            TipCategoryService tipCategoryService,
            ActivityService activityService,
            ContactService contactService) {
        this.destinationService = destinationService;
        this.attractionService = attractionService;
        this.eventService = eventService;
        this.hotelService = hotelService;
        this.tipsService = tipsService;
        this.tipCategoryService = tipCategoryService;
        this.activityService = activityService;
        this.contactService = contactService;
    }

    @PostMapping({ "/tip", "/tip/" })
    public ResponseEntity<Response> createTip(
            @RequestBody @Valid TipCreateDTO dto) {
        tipsService.createTip(dto);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Tip Created Successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }// all exceptions here should be handled in exceptionhandelers.

    @DeleteMapping("/tip/{id}")
    public ResponseEntity<Response> deleteTip(
            @PathVariable long id) {
        boolean deleted = tipsService.deleteTip(id);
        Response response = new Response();
        if (deleted) {
            response.setStatusCode("200");
            response.setStatusMsg("Tip Deleted Successfully");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Tip not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PatchMapping({ "/tip", "/tip/" })
    public ResponseEntity<Response> updateTip(
            @RequestBody @Valid TipUpdateDTO dto) {
        boolean updated = tipsService.updateTip(dto);
        Response response = new Response();
        if (updated) {
            response.setStatusCode("200");
            response.setStatusMsg("Successful");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Tip not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping({ "/hotel", "/hotel/" })
    public ResponseEntity<Response> createHotel(@RequestBody HotelCreateDTO dto) {
        hotelService.createHotel(dto);
        Response response = new Response();
        response.setStatusMsg("Successful");
        response.setStatusCode("200");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping({ "/hotel", "/hotel/" })
    public ResponseEntity<Response> updateHotel(@RequestBody HotelUpdateDTO dto) {
        boolean updated = hotelService.updateHotelFields(dto);
        Response response = new Response();
        if (updated) {
            response.setStatusMsg("Hotel updated successfully");
            response.setStatusCode("200");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Hotel not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/hotel/{id}")
    public ResponseEntity<Response> deleteHotel(@PathVariable Long id) {
        boolean deleted = hotelService.deleteHotel(id);
        Response response = new Response();
        if (deleted) {
            response.setStatusMsg("Successful");
            response.setStatusCode("200");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Hotel not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping({ "/event", "/event/" })
    public ResponseEntity<Response> createEvent(@RequestBody EventCreateDTO dto) {
        eventService.createEvent(dto);
        Response response = new Response();
        response.setStatusMsg("Successful");
        response.setStatusCode("200");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping({ "/event", "/event/" })
    public ResponseEntity<Response> updateEvent(@RequestBody EventUpdateDTO dto) {
        boolean updated = eventService.updateEventFields(dto);
        Response response = new Response();
        if (updated) {
            response.setStatusMsg("Event updated successfully");
            response.setStatusCode("200");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Event not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/event/{id}")
    public ResponseEntity<Response> deleteEvent(@PathVariable Long id) {
        boolean deleted = eventService.deleteEvent(id);
        Response response = new Response();
        if (deleted) {
            response.setStatusMsg("Successful");
            response.setStatusCode("200");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Event not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping({ "/attraction", "/attraction/" })
    public ResponseEntity<Response> saveAttraction(
            @RequestHeader("invocationFrom") String invocationFrom,
            @RequestBody AttractionCreateDTO dto) {
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        attractionService.createAttraction(dto);
        Response response = new Response();
        response.setStatusMsg("Successful");
        response.setStatusCode("200");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("issaved", "true")
                .body(response);
    }

    @DeleteMapping("/attraction/{id}")
    public ResponseEntity<Response> deleteAttraction(
            @PathVariable long id) {
        boolean deleted = attractionService.deleteAttraction(id);

        Response response = new Response();
        if (deleted) {
            response.setStatusCode("200");
            response.setStatusMsg("Successful");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(response);
        } else {
            response.setStatusCode("404");
            response.setStatusMsg("Attraction not found");
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(response);
        }
    }

    @PatchMapping({ "/attraction", "/attraction/" })
    public ResponseEntity<Response> updateAttraction(
            @RequestBody AttractionUpdateDTO dto) {
        Response response = new Response();
        boolean isUpdated = attractionService.updateAttractionFields(dto);

        if (isUpdated) {
            response.setStatusCode("200");
            response.setStatusMsg("Attraction updated successfully");
            return ResponseEntity.status(200).body(response);
        } else {
            response.setStatusCode("404");
            response.setStatusMsg("Attraction not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping({ "/destination", "/destination/" })
    public ResponseEntity<Response> createDestination(
            @RequestHeader("invocationFrom") String invocationFrom,
            @RequestBody @Valid DestinationCreateDTO dto) {
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        destinationService.createDestination(dto);
        Response response = new Response();
        response.setStatusMsg("Successful");
        response.setStatusCode("200");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("issaved", "true")
                .body(response);
    }

    @DeleteMapping("/destination/{id}")
    public ResponseEntity<Response> deleteDestination(
            @PathVariable long id) {
        boolean deleted = destinationService.deleteDestination(id);

        Response response = new Response();
        if (deleted) {
            response.setStatusCode("200");
            response.setStatusMsg("Successful");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(response);
        } else {
            response.setStatusCode("404");
            response.setStatusMsg("Destination not found");
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(response);
        }
    }

    @PatchMapping({ "/destination", "/destination/" })
    public ResponseEntity<Response> updateDestination(@RequestBody @Valid DestinationUpdateDTO dto) {
        Response response = new Response();
        boolean isUpdated = destinationService.updateDestinationFields(dto);

        if (isUpdated) {
            response.setStatusCode("200");
            response.setStatusMsg("Destination updated successfully");
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            response.setStatusCode("404");
            response.setStatusMsg("Destination not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    // TIP CATEGORY ENDPOINTS
    @PostMapping({ "/tipCategory", "/tipCategory/" })
    public ResponseEntity<Response> createTipCategory(
            @RequestBody @Valid TipCategoryCreateDTO dto) {
        tipCategoryService.createTipCategory(dto);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Tip Category Created Successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping({ "/tipCategory", "/tipCategory/" })
    public ResponseEntity<Response> updateTipCategory(
            @RequestBody @Valid TipCategoryUpdateDTO dto) {
        boolean updated = tipCategoryService.updateTipCategory(dto);
        Response response = new Response();
        if (updated) {
            response.setStatusCode("200");
            response.setStatusMsg("Tip Category Updated Successfully");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Tip Category not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/tipCategory/{id}")
    public ResponseEntity<Response> deleteTipCategory(
            @PathVariable Long id) {
        boolean deleted = tipCategoryService.deleteTipCategory(id);
        Response response = new Response();
        if (deleted) {
            response.setStatusCode("200");
            response.setStatusMsg("Tip Category Deleted Successfully");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Tip Category not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    // ACTIVITY ENDPOINTS
    @PostMapping({ "/activity", "/activity/" })
    public ResponseEntity<Response> createActivity(
            @RequestBody @Valid ActivityCreateDTO dto) {
        activityService.createActivity(dto);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Activity Created Successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping({ "/activity", "/activity/" })
    public ResponseEntity<Response> updateActivity(
            @RequestBody @Valid ActivityUpdateDTO dto) {
        boolean updated = activityService.updateActivity(dto);
        Response response = new Response();
        if (updated) {
            response.setStatusCode("200");
            response.setStatusMsg("Activity Updated Successfully");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Activity not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/activity/{id}")
    public ResponseEntity<Response> deleteActivity(
            @PathVariable Long id) {
        boolean deleted = activityService.deleteActivity(id);
        Response response = new Response();
        if (deleted) {
            response.setStatusCode("200");
            response.setStatusMsg("Activity Deleted Successfully");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Activity not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @GetMapping({ "/contacts", "/contacts/" })
    public ResponseEntity<List<Contact>> getAllContacts() {
        return ResponseEntity.ok(contactService.getAllMsg());
    }

    @DeleteMapping("/contact/{id}")
    public ResponseEntity<Response> deleteContact(@PathVariable long id) {
        boolean deleted = contactService.deleteMsg(id);
        Response response = new Response();
        if (deleted) {
            response.setStatusCode("200");
            response.setStatusMsg("Contact Message Deleted Successfully");
            return ResponseEntity.ok(response);
        } else {
            response.setStatusMsg("Message not found");
            response.setStatusCode("404");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @GetMapping({ "/activities", "/activities/" })
    public ResponseEntity<List<com.project.ToEgypt.models.dto.Activity.ActivityResponseDTO>> getAllActivities() {
        return ResponseEntity.ok(activityService.getAllActivities());
    }
}
